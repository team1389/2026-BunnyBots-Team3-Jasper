// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
//import frc.robot.commands.Autos;
import frc.robot.commands.IntakeCmd;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.commands.Autos;
import frc.robot.commands.ManualPivotCmd;
import frc.robot.commands.PivotCmd;
import frc.robot.subsystems.PivotSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  IntakeSubsystem intakeSubsystem = new IntakeSubsystem();
  private final PivotSubsystem pivotSubsystem = new PivotSubsystem();
 

  // Replace with CommandPS4Controller or CommandJoystick if needed
  private final CommandXboxController manipController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  public void configureBindings() {
    manipController.rightTrigger().whileTrue(new IntakeCmd(intakeSubsystem, 0.5));
    manipController.rightBumper().whileTrue(new IntakeCmd(intakeSubsystem, -0.5));
    
  private void configureBindings() {
    //Pivot bindings
    //if wanted, to the specific angles given if we want to go automatically.
    //manipController.a().onTrue(new PivotCmd(pivotSubsystem, -18));
    //manipController.b().onTrue(new PivotCmd(pivotSubsystem, 18));
    //manipController.y().onTrue(new PivotCmd(pivotSubsystem, 47));
    manipController.povUp().whileTrue(new ManualPivotCmd(pivotSubsystem, 1));
    manipController.povDown().whileTrue(new ManualPivotCmd(pivotSubsystem, -1));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    //return Autos.exampleAuto(null);
    return null;
  }
}
