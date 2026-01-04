package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
@Autowired
    private StudentRepository repository;
    @GetMapping("/getStudents")
    public List<Student> getStudents(){
return repository.findAll();
    }

    @RequestMapping("/addStudent")
    public void addStudent(){
        repository.saveAll(List.of(
                new Student("shyam",25),
                new Student("Navya",2),
                new Student("sholpi",25)
        ));
    }
}
