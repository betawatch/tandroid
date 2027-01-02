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
public final class azh {
    public static final azh b;
    public static final azh c;
    public static final azh[] d;
    public static final /* synthetic */ azh[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    azh EF0;

    static {
        s2i s2iVar = s2i.f;
        azh azhVar = new azh("DOUBLE", 0, 0, 1, s2iVar);
        s2i s2iVar2 = s2i.e;
        azh azhVar2 = new azh("FLOAT", 1, 1, 1, s2iVar2);
        s2i s2iVar3 = s2i.d;
        azh azhVar3 = new azh("INT64", 2, 2, 1, s2iVar3);
        azh azhVar4 = new azh("UINT64", 3, 3, 1, s2iVar3);
        s2i s2iVar4 = s2i.c;
        azh azhVar5 = new azh("INT32", 4, 4, 1, s2iVar4);
        azh azhVar6 = new azh("FIXED64", 5, 5, 1, s2iVar3);
        azh azhVar7 = new azh("FIXED32", 6, 6, 1, s2iVar4);
        s2i s2iVar5 = s2i.h;
        azh azhVar8 = new azh("BOOL", 7, 7, 1, s2iVar5);
        s2i s2iVar6 = s2i.n;
        azh azhVar9 = new azh("STRING", 8, 8, 1, s2iVar6);
        s2i s2iVar7 = s2i.w;
        azh azhVar10 = new azh("MESSAGE", 9, 9, 1, s2iVar7);
        s2i s2iVar8 = s2i.r;
        azh azhVar11 = new azh("BYTES", 10, 10, 1, s2iVar8);
        azh azhVar12 = new azh("UINT32", 11, 11, 1, s2iVar4);
        s2i s2iVar9 = s2i.s;
        azh azhVar13 = new azh("ENUM", 12, 12, 1, s2iVar9);
        azh azhVar14 = new azh("SFIXED32", 13, 13, 1, s2iVar4);
        azh azhVar15 = new azh("SFIXED64", 14, 14, 1, s2iVar3);
        azh azhVar16 = new azh("SINT32", 15, 15, 1, s2iVar4);
        azh azhVar17 = new azh("SINT64", 16, 16, 1, s2iVar3);
        azh azhVar18 = new azh("GROUP", 17, 17, 1, s2iVar7);
        azh azhVar19 = new azh("DOUBLE_LIST", 18, 18, 2, s2iVar);
        azh azhVar20 = new azh("FLOAT_LIST", 19, 19, 2, s2iVar2);
        azh azhVar21 = new azh("INT64_LIST", 20, 20, 2, s2iVar3);
        azh azhVar22 = new azh("UINT64_LIST", 21, 21, 2, s2iVar3);
        azh azhVar23 = new azh("INT32_LIST", 22, 22, 2, s2iVar4);
        azh azhVar24 = new azh("FIXED64_LIST", 23, 23, 2, s2iVar3);
        azh azhVar25 = new azh("FIXED32_LIST", 24, 24, 2, s2iVar4);
        azh azhVar26 = new azh("BOOL_LIST", 25, 25, 2, s2iVar5);
        azh azhVar27 = new azh("STRING_LIST", 26, 26, 2, s2iVar6);
        azh azhVar28 = new azh("MESSAGE_LIST", 27, 27, 2, s2iVar7);
        azh azhVar29 = new azh("BYTES_LIST", 28, 28, 2, s2iVar8);
        azh azhVar30 = new azh("UINT32_LIST", 29, 29, 2, s2iVar4);
        azh azhVar31 = new azh("ENUM_LIST", 30, 30, 2, s2iVar9);
        azh azhVar32 = new azh("SFIXED32_LIST", 31, 31, 2, s2iVar4);
        azh azhVar33 = new azh("SFIXED64_LIST", 32, 32, 2, s2iVar3);
        azh azhVar34 = new azh("SINT32_LIST", 33, 33, 2, s2iVar4);
        azh azhVar35 = new azh("SINT64_LIST", 34, 34, 2, s2iVar3);
        azh azhVar36 = new azh("DOUBLE_LIST_PACKED", 35, 35, 3, s2iVar);
        b = azhVar36;
        azh azhVar37 = new azh("FLOAT_LIST_PACKED", 36, 36, 3, s2iVar2);
        azh azhVar38 = new azh("INT64_LIST_PACKED", 37, 37, 3, s2iVar3);
        azh azhVar39 = new azh("UINT64_LIST_PACKED", 38, 38, 3, s2iVar3);
        azh azhVar40 = new azh("INT32_LIST_PACKED", 39, 39, 3, s2iVar4);
        azh azhVar41 = new azh("FIXED64_LIST_PACKED", 40, 40, 3, s2iVar3);
        azh azhVar42 = new azh("FIXED32_LIST_PACKED", 41, 41, 3, s2iVar4);
        azh azhVar43 = new azh("BOOL_LIST_PACKED", 42, 42, 3, s2iVar5);
        azh azhVar44 = new azh("UINT32_LIST_PACKED", 43, 43, 3, s2iVar4);
        azh azhVar45 = new azh("ENUM_LIST_PACKED", 44, 44, 3, s2iVar9);
        azh azhVar46 = new azh("SFIXED32_LIST_PACKED", 45, 45, 3, s2iVar4);
        azh azhVar47 = new azh("SFIXED64_LIST_PACKED", 46, 46, 3, s2iVar3);
        azh azhVar48 = new azh("SINT32_LIST_PACKED", 47, 47, 3, s2iVar4);
        azh azhVar49 = new azh("SINT64_LIST_PACKED", 48, 48, 3, s2iVar3);
        c = azhVar49;
        e = new azh[]{azhVar, azhVar2, azhVar3, azhVar4, azhVar5, azhVar6, azhVar7, azhVar8, azhVar9, azhVar10, azhVar11, azhVar12, azhVar13, azhVar14, azhVar15, azhVar16, azhVar17, azhVar18, azhVar19, azhVar20, azhVar21, azhVar22, azhVar23, azhVar24, azhVar25, azhVar26, azhVar27, azhVar28, azhVar29, azhVar30, azhVar31, azhVar32, azhVar33, azhVar34, azhVar35, azhVar36, azhVar37, azhVar38, azhVar39, azhVar40, azhVar41, azhVar42, azhVar43, azhVar44, azhVar45, azhVar46, azhVar47, azhVar48, azhVar49, new azh("GROUP_LIST", 49, 49, 2, s2iVar7), new azh("MAP", 50, 50, 4, s2i.b)};
        azh[] values = values();
        d = new azh[values.length];
        for (azh azhVar50 : values) {
            d[azhVar50.a] = azhVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public azh(String str, int i, int i2, int i3, s2i s2iVar) {
        this.a = i2;
        int i4 = kzh.a[qm8.F(i3)];
        if (i4 == 1) {
            Class cls = s2iVar.a;
        } else if (i4 == 2) {
            Class cls2 = s2iVar.a;
        }
        if (i3 == 1) {
            int i5 = kzh.b[s2iVar.ordinal()];
        }
    }

    public static azh[] values() {
        return (azh[]) e.clone();
    }
}
