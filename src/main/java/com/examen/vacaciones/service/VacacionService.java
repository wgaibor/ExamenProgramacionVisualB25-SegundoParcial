package com.examen.vacaciones.service;

import com.examen.vacaciones.dto.VacacionDTO;
import com.examen.vacaciones.entity.Vacacion;
import com.examen.vacaciones.repository.VacacionRepository;
import jakarta.transaction.Transactional;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class VacacionService {

    private final VacacionRepository vacacionRepository;

    public VacacionService(VacacionRepository vacacionRepository) {
        this.vacacionRepository = vacacionRepository;
    }

    public VacacionDTO crear(VacacionDTO vacacionDTO, String usuarioCreacion) {
        // TODO EXAMEN (PASO 1): validar que nombreEmpleado no sea null ni vacío.
        // TODO EXAMEN (PASO 2): validar que fechaInicio y fechaFin no sean null.
        // TODO EXAMEN (PASO 3): validar regla de negocio: fechaFin NO puede ser menor que fechaInicio.
        // TODO EXAMEN (PASO 4): convertir DTO a entidad usando convertirAEntidad(vacacionDTO).
        // TODO EXAMEN (PASO 5): asignar estado "A" y usrCreacion con el header recibido.
        // TODO EXAMEN (PASO 6): guardar en base con vacacionRepository.save(...).
        // TODO EXAMEN (PASO 7): convertir la entidad guardada a DTO y retornar.
        throw new UnsupportedOperationException("TODO: implementar crear");
    }

    public List<VacacionDTO> obtenerTodas() {
        // TODO EXAMEN (PASO 1): obtener todas las vacaciones usando vacacionRepository.findAll().
        // TODO EXAMEN (PASO 2): mapear cada entidad a DTO con convertirADTO(...).
        // TODO EXAMEN (PASO 3): retornar la lista mapeada.
        return Collections.emptyList();
    }

    public Optional<VacacionDTO> obtenerPorId(Integer idVacacion) {
        // TODO EXAMEN (PASO 1): buscar por id con vacacionRepository.findById(idVacacion).
        // TODO EXAMEN (PASO 2): si existe, mapear a DTO.
        // TODO EXAMEN (PASO 3): si no existe, retornar Optional.empty().
        return Optional.empty();
    }

    public Optional<VacacionDTO> actualizar(Integer idVacacion, VacacionDTO vacacionDTO, String usuarioModifica) {
        // TODO EXAMEN (PASO 1): buscar el registro por id.
        // TODO EXAMEN (PASO 2): si no existe, retornar Optional.empty().
        // TODO EXAMEN (PASO 3): validar fechas (fechaFin >= fechaInicio) antes de guardar.
        // TODO EXAMEN (PASO 4): actualizar campos editables: nombreEmpleado, fechaInicio, fechaFin, motivo.
        // TODO EXAMEN (PASO 5): actualizar usrUltModificacion con el header recibido.
        // TODO EXAMEN (PASO 6): guardar entidad actualizada y mapear a DTO.
        return Optional.empty();
    }

    public Optional<VacacionDTO> inactivar(Integer idVacacion, String usuarioModifica) {
        // TODO EXAMEN (PASO 1): buscar el registro por id.
        // TODO EXAMEN (PASO 2): si no existe, retornar Optional.empty().
        // TODO EXAMEN (PASO 3): realizar baja lógica: estado = "I" (NO eliminar físicamente).
        // TODO EXAMEN (PASO 4): asignar usrUltModificacion.
        // TODO EXAMEN (PASO 5): guardar y retornar DTO actualizado.
        return Optional.empty();
    }

    private VacacionDTO convertirADTO(Vacacion vacacion) {
        VacacionDTO dto = new VacacionDTO();
        dto.setIdVacacion(vacacion.getIdVacacion());
        dto.setNombreEmpleado(vacacion.getNombreEmpleado());
        dto.setFechaInicio(vacacion.getFechaInicio());
        dto.setFechaFin(vacacion.getFechaFin());
        dto.setMotivo(vacacion.getMotivo());
        dto.setEstado(vacacion.getEstado());
        return dto;
    }

    private Vacacion convertirAEntidad(VacacionDTO dto) {
        Vacacion entity = new Vacacion();
        entity.setIdVacacion(dto.getIdVacacion());
        entity.setNombreEmpleado(dto.getNombreEmpleado());
        entity.setFechaInicio(dto.getFechaInicio());
        entity.setFechaFin(dto.getFechaFin());
        entity.setMotivo(dto.getMotivo());
        entity.setEstado(dto.getEstado());
        return entity;
    }
}
