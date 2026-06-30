import java .util.*;
public class Project1{
    public static void main(String[]args){
        ArrayList<Student> std=new ArrayList<>();
        Student s1=new Student(101,"Sudhan",4,"CSE","B");
        Student s2=new Student(102,"Vikash",3,"B-COM","A");
        Student s3=new Student(103,"Viji",3,"IT","C");
        Student s4=new Student(104,"Raj",1,"EEE","D");
        Student s5=new Student(5,"Sam",5,"ECE","E");

        std.add(s1);
        std.add(s2);
        std.add(s3);
        std.add(s4);
        std.add(s5);
        for(Student s:std){
            s.display();
        }


    }

}
class Student{
    int rollno;
    String name;
    int year;
    String branch;
    String section;

public Student(int rollno,String name,int year,String branch,String section){
    this.rollno=rollno;
    this.name=name;
    this.year=year;
    this.branch=branch;
    this.section=section;
}
void display(){
    System.out.println("Rollno :"+rollno);
    System.out.println("Name :"+name);
    System.out.println("Year :"+year);
    System.out.println("Branch :"+branch);
    System.out.println("Section :"+section);
    System.out.println("**************************");
}
}
