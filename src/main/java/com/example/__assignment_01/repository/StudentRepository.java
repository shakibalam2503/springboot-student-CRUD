package com.example.__assignment_01.repository;

import com.example.__assignment_01.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
