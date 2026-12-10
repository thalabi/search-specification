package com.kerneldc.searchspecification.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class TestEntity extends AbstractPersistableEntity {

	private static final long serialVersionUID = 1L;

	@Setter(AccessLevel.NONE)
	private String naturalKey;
	
//	private String stringField;
//	private Short shortField;
//	private Integer integerField;
//	private Double doubleField;
//	private Float floatField;
//	private BigDecimal bigDecimalField;
	private Date dateField;
//	private LocalDateTime localDateTimeField;
	
	private Byte unhandledDataTypeField;


	public void setNaturalKey(String naturalKey) {
		this.naturalKey = naturalKey;
		setLogicalKeyHolder();
	}

	@Override
	protected void setLogicalKeyHolder() {
		var logicalKeyHolder = LogicalKeyHolder.build(naturalKey);
		setLogicalKeyHolder(logicalKeyHolder);
	}
}
