package com.springboot_mvc_notations;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringautowiringdemoApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringautowiringdemoApplication.class, args);

        Student student = context.getBean(Student.class);
        student.display();
    }
}
