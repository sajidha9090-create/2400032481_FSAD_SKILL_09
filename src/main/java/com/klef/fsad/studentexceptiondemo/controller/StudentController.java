package com.klef.fsad.studentexceptiondemo.controller;

import org.springframework.web.bind.annotation.*;

import com.klef.fsad.studentexceptiondemo.model.Student;
import com.klef.fsad.studentexceptiondemo.exception.StudentNotFoundException;
import com.klef.fsad.studentexceptiondemo.exception.InvalidInputException;

@RestController
public class StudentController 
{

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable String id)
    {

        int studentId;

        try 
        {
            studentId = Integer.parseInt(id);
        } 
        catch (NumberFormatException e) 
        {
            throw new InvalidInputException("Student ID must be a number");
        }

        if(studentId != 5)
        {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return new Student(5,"Sajidha","CSE");
    }
}