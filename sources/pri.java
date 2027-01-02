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
public final class pri {
    public static final pri b;
    public static final pri c;
    public static final pri[] d;
    public static final /* synthetic */ pri[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    pri EF0;

    static {
        ksi ksiVar = ksi.f;
        pri priVar = new pri("DOUBLE", 0, 0, 1, ksiVar);
        ksi ksiVar2 = ksi.e;
        pri priVar2 = new pri("FLOAT", 1, 1, 1, ksiVar2);
        ksi ksiVar3 = ksi.d;
        pri priVar3 = new pri("INT64", 2, 2, 1, ksiVar3);
        pri priVar4 = new pri("UINT64", 3, 3, 1, ksiVar3);
        ksi ksiVar4 = ksi.c;
        pri priVar5 = new pri("INT32", 4, 4, 1, ksiVar4);
        pri priVar6 = new pri("FIXED64", 5, 5, 1, ksiVar3);
        pri priVar7 = new pri("FIXED32", 6, 6, 1, ksiVar4);
        ksi ksiVar5 = ksi.h;
        pri priVar8 = new pri("BOOL", 7, 7, 1, ksiVar5);
        ksi ksiVar6 = ksi.n;
        pri priVar9 = new pri("STRING", 8, 8, 1, ksiVar6);
        ksi ksiVar7 = ksi.w;
        pri priVar10 = new pri("MESSAGE", 9, 9, 1, ksiVar7);
        ksi ksiVar8 = ksi.r;
        pri priVar11 = new pri("BYTES", 10, 10, 1, ksiVar8);
        pri priVar12 = new pri("UINT32", 11, 11, 1, ksiVar4);
        ksi ksiVar9 = ksi.s;
        pri priVar13 = new pri("ENUM", 12, 12, 1, ksiVar9);
        pri priVar14 = new pri("SFIXED32", 13, 13, 1, ksiVar4);
        pri priVar15 = new pri("SFIXED64", 14, 14, 1, ksiVar3);
        pri priVar16 = new pri("SINT32", 15, 15, 1, ksiVar4);
        pri priVar17 = new pri("SINT64", 16, 16, 1, ksiVar3);
        pri priVar18 = new pri("GROUP", 17, 17, 1, ksiVar7);
        pri priVar19 = new pri("DOUBLE_LIST", 18, 18, 2, ksiVar);
        pri priVar20 = new pri("FLOAT_LIST", 19, 19, 2, ksiVar2);
        pri priVar21 = new pri("INT64_LIST", 20, 20, 2, ksiVar3);
        pri priVar22 = new pri("UINT64_LIST", 21, 21, 2, ksiVar3);
        pri priVar23 = new pri("INT32_LIST", 22, 22, 2, ksiVar4);
        pri priVar24 = new pri("FIXED64_LIST", 23, 23, 2, ksiVar3);
        pri priVar25 = new pri("FIXED32_LIST", 24, 24, 2, ksiVar4);
        pri priVar26 = new pri("BOOL_LIST", 25, 25, 2, ksiVar5);
        pri priVar27 = new pri("STRING_LIST", 26, 26, 2, ksiVar6);
        pri priVar28 = new pri("MESSAGE_LIST", 27, 27, 2, ksiVar7);
        pri priVar29 = new pri("BYTES_LIST", 28, 28, 2, ksiVar8);
        pri priVar30 = new pri("UINT32_LIST", 29, 29, 2, ksiVar4);
        pri priVar31 = new pri("ENUM_LIST", 30, 30, 2, ksiVar9);
        pri priVar32 = new pri("SFIXED32_LIST", 31, 31, 2, ksiVar4);
        pri priVar33 = new pri("SFIXED64_LIST", 32, 32, 2, ksiVar3);
        pri priVar34 = new pri("SINT32_LIST", 33, 33, 2, ksiVar4);
        pri priVar35 = new pri("SINT64_LIST", 34, 34, 2, ksiVar3);
        pri priVar36 = new pri("DOUBLE_LIST_PACKED", 35, 35, 3, ksiVar);
        b = priVar36;
        pri priVar37 = new pri("FLOAT_LIST_PACKED", 36, 36, 3, ksiVar2);
        pri priVar38 = new pri("INT64_LIST_PACKED", 37, 37, 3, ksiVar3);
        pri priVar39 = new pri("UINT64_LIST_PACKED", 38, 38, 3, ksiVar3);
        pri priVar40 = new pri("INT32_LIST_PACKED", 39, 39, 3, ksiVar4);
        pri priVar41 = new pri("FIXED64_LIST_PACKED", 40, 40, 3, ksiVar3);
        pri priVar42 = new pri("FIXED32_LIST_PACKED", 41, 41, 3, ksiVar4);
        pri priVar43 = new pri("BOOL_LIST_PACKED", 42, 42, 3, ksiVar5);
        pri priVar44 = new pri("UINT32_LIST_PACKED", 43, 43, 3, ksiVar4);
        pri priVar45 = new pri("ENUM_LIST_PACKED", 44, 44, 3, ksiVar9);
        pri priVar46 = new pri("SFIXED32_LIST_PACKED", 45, 45, 3, ksiVar4);
        pri priVar47 = new pri("SFIXED64_LIST_PACKED", 46, 46, 3, ksiVar3);
        pri priVar48 = new pri("SINT32_LIST_PACKED", 47, 47, 3, ksiVar4);
        pri priVar49 = new pri("SINT64_LIST_PACKED", 48, 48, 3, ksiVar3);
        c = priVar49;
        e = new pri[]{priVar, priVar2, priVar3, priVar4, priVar5, priVar6, priVar7, priVar8, priVar9, priVar10, priVar11, priVar12, priVar13, priVar14, priVar15, priVar16, priVar17, priVar18, priVar19, priVar20, priVar21, priVar22, priVar23, priVar24, priVar25, priVar26, priVar27, priVar28, priVar29, priVar30, priVar31, priVar32, priVar33, priVar34, priVar35, priVar36, priVar37, priVar38, priVar39, priVar40, priVar41, priVar42, priVar43, priVar44, priVar45, priVar46, priVar47, priVar48, priVar49, new pri("GROUP_LIST", 49, 49, 2, ksiVar7), new pri("MAP", 50, 50, 4, ksi.b)};
        pri[] values = values();
        d = new pri[values.length];
        for (pri priVar50 : values) {
            d[priVar50.a] = priVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pri(String str, int i, int i2, int i3, ksi ksiVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = ksiVar.a;
        } else if (i4 == 3) {
            Class cls2 = ksiVar.a;
        }
        if (i3 == 1) {
            ksi ksiVar2 = ksi.b;
            ksiVar.ordinal();
        }
    }

    public static pri[] values() {
        return (pri[]) e.clone();
    }
}
