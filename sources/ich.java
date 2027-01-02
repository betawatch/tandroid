// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ich {
    public static final ich b;
    public static final ich c;
    public static final ich[] d;
    public static final /* synthetic */ ich[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    ich EF0;

    static {
        ehh ehhVar = ehh.f;
        ich ichVar = new ich("DOUBLE", 0, 0, 1, ehhVar);
        ehh ehhVar2 = ehh.e;
        ich ichVar2 = new ich("FLOAT", 1, 1, 1, ehhVar2);
        ehh ehhVar3 = ehh.d;
        ich ichVar3 = new ich("INT64", 2, 2, 1, ehhVar3);
        ich ichVar4 = new ich("UINT64", 3, 3, 1, ehhVar3);
        ehh ehhVar4 = ehh.c;
        ich ichVar5 = new ich("INT32", 4, 4, 1, ehhVar4);
        ich ichVar6 = new ich("FIXED64", 5, 5, 1, ehhVar3);
        ich ichVar7 = new ich("FIXED32", 6, 6, 1, ehhVar4);
        ehh ehhVar5 = ehh.h;
        ich ichVar8 = new ich("BOOL", 7, 7, 1, ehhVar5);
        ehh ehhVar6 = ehh.n;
        ich ichVar9 = new ich("STRING", 8, 8, 1, ehhVar6);
        ehh ehhVar7 = ehh.w;
        ich ichVar10 = new ich("MESSAGE", 9, 9, 1, ehhVar7);
        ehh ehhVar8 = ehh.r;
        ich ichVar11 = new ich("BYTES", 10, 10, 1, ehhVar8);
        ich ichVar12 = new ich("UINT32", 11, 11, 1, ehhVar4);
        ehh ehhVar9 = ehh.s;
        ich ichVar13 = new ich("ENUM", 12, 12, 1, ehhVar9);
        ich ichVar14 = new ich("SFIXED32", 13, 13, 1, ehhVar4);
        ich ichVar15 = new ich("SFIXED64", 14, 14, 1, ehhVar3);
        ich ichVar16 = new ich("SINT32", 15, 15, 1, ehhVar4);
        ich ichVar17 = new ich("SINT64", 16, 16, 1, ehhVar3);
        ich ichVar18 = new ich("GROUP", 17, 17, 1, ehhVar7);
        ich ichVar19 = new ich("DOUBLE_LIST", 18, 18, 2, ehhVar);
        ich ichVar20 = new ich("FLOAT_LIST", 19, 19, 2, ehhVar2);
        ich ichVar21 = new ich("INT64_LIST", 20, 20, 2, ehhVar3);
        ich ichVar22 = new ich("UINT64_LIST", 21, 21, 2, ehhVar3);
        ich ichVar23 = new ich("INT32_LIST", 22, 22, 2, ehhVar4);
        ich ichVar24 = new ich("FIXED64_LIST", 23, 23, 2, ehhVar3);
        ich ichVar25 = new ich("FIXED32_LIST", 24, 24, 2, ehhVar4);
        ich ichVar26 = new ich("BOOL_LIST", 25, 25, 2, ehhVar5);
        ich ichVar27 = new ich("STRING_LIST", 26, 26, 2, ehhVar6);
        ich ichVar28 = new ich("MESSAGE_LIST", 27, 27, 2, ehhVar7);
        ich ichVar29 = new ich("BYTES_LIST", 28, 28, 2, ehhVar8);
        ich ichVar30 = new ich("UINT32_LIST", 29, 29, 2, ehhVar4);
        ich ichVar31 = new ich("ENUM_LIST", 30, 30, 2, ehhVar9);
        ich ichVar32 = new ich("SFIXED32_LIST", 31, 31, 2, ehhVar4);
        ich ichVar33 = new ich("SFIXED64_LIST", 32, 32, 2, ehhVar3);
        ich ichVar34 = new ich("SINT32_LIST", 33, 33, 2, ehhVar4);
        ich ichVar35 = new ich("SINT64_LIST", 34, 34, 2, ehhVar3);
        ich ichVar36 = new ich("DOUBLE_LIST_PACKED", 35, 35, 3, ehhVar);
        b = ichVar36;
        ich ichVar37 = new ich("FLOAT_LIST_PACKED", 36, 36, 3, ehhVar2);
        ich ichVar38 = new ich("INT64_LIST_PACKED", 37, 37, 3, ehhVar3);
        ich ichVar39 = new ich("UINT64_LIST_PACKED", 38, 38, 3, ehhVar3);
        ich ichVar40 = new ich("INT32_LIST_PACKED", 39, 39, 3, ehhVar4);
        ich ichVar41 = new ich("FIXED64_LIST_PACKED", 40, 40, 3, ehhVar3);
        ich ichVar42 = new ich("FIXED32_LIST_PACKED", 41, 41, 3, ehhVar4);
        ich ichVar43 = new ich("BOOL_LIST_PACKED", 42, 42, 3, ehhVar5);
        ich ichVar44 = new ich("UINT32_LIST_PACKED", 43, 43, 3, ehhVar4);
        ich ichVar45 = new ich("ENUM_LIST_PACKED", 44, 44, 3, ehhVar9);
        ich ichVar46 = new ich("SFIXED32_LIST_PACKED", 45, 45, 3, ehhVar4);
        ich ichVar47 = new ich("SFIXED64_LIST_PACKED", 46, 46, 3, ehhVar3);
        ich ichVar48 = new ich("SINT32_LIST_PACKED", 47, 47, 3, ehhVar4);
        ich ichVar49 = new ich("SINT64_LIST_PACKED", 48, 48, 3, ehhVar3);
        c = ichVar49;
        e = new ich[]{ichVar, ichVar2, ichVar3, ichVar4, ichVar5, ichVar6, ichVar7, ichVar8, ichVar9, ichVar10, ichVar11, ichVar12, ichVar13, ichVar14, ichVar15, ichVar16, ichVar17, ichVar18, ichVar19, ichVar20, ichVar21, ichVar22, ichVar23, ichVar24, ichVar25, ichVar26, ichVar27, ichVar28, ichVar29, ichVar30, ichVar31, ichVar32, ichVar33, ichVar34, ichVar35, ichVar36, ichVar37, ichVar38, ichVar39, ichVar40, ichVar41, ichVar42, ichVar43, ichVar44, ichVar45, ichVar46, ichVar47, ichVar48, ichVar49, new ich("GROUP_LIST", 49, 49, 2, ehhVar7), new ich("MAP", 50, 50, 4, ehh.b)};
        ich[] values = values();
        d = new ich[values.length];
        for (ich ichVar50 : values) {
            d[ichVar50.a] = ichVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ich(String str, int i, int i2, int i3, ehh ehhVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = ehhVar.a;
        } else if (i4 == 3) {
            Class cls2 = ehhVar.a;
        }
        if (i3 == 1) {
            ehh ehhVar2 = ehh.b;
            ehhVar.ordinal();
        }
    }

    public static ich[] values() {
        return (ich[]) e.clone();
    }
}
