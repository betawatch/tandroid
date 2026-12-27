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
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dwg {
    public static final dwg b;
    public static final dwg c;
    public static final dwg[] d;
    public static final /* synthetic */ dwg[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    dwg EF0;

    static {
        uzg uzgVar = uzg.f;
        dwg dwgVar = new dwg("DOUBLE", 0, 0, 1, uzgVar);
        uzg uzgVar2 = uzg.e;
        dwg dwgVar2 = new dwg("FLOAT", 1, 1, 1, uzgVar2);
        uzg uzgVar3 = uzg.d;
        dwg dwgVar3 = new dwg("INT64", 2, 2, 1, uzgVar3);
        dwg dwgVar4 = new dwg("UINT64", 3, 3, 1, uzgVar3);
        uzg uzgVar4 = uzg.c;
        dwg dwgVar5 = new dwg("INT32", 4, 4, 1, uzgVar4);
        dwg dwgVar6 = new dwg("FIXED64", 5, 5, 1, uzgVar3);
        dwg dwgVar7 = new dwg("FIXED32", 6, 6, 1, uzgVar4);
        uzg uzgVar5 = uzg.h;
        dwg dwgVar8 = new dwg("BOOL", 7, 7, 1, uzgVar5);
        uzg uzgVar6 = uzg.n;
        dwg dwgVar9 = new dwg("STRING", 8, 8, 1, uzgVar6);
        uzg uzgVar7 = uzg.w;
        dwg dwgVar10 = new dwg("MESSAGE", 9, 9, 1, uzgVar7);
        uzg uzgVar8 = uzg.r;
        dwg dwgVar11 = new dwg("BYTES", 10, 10, 1, uzgVar8);
        dwg dwgVar12 = new dwg("UINT32", 11, 11, 1, uzgVar4);
        uzg uzgVar9 = uzg.s;
        dwg dwgVar13 = new dwg("ENUM", 12, 12, 1, uzgVar9);
        dwg dwgVar14 = new dwg("SFIXED32", 13, 13, 1, uzgVar4);
        dwg dwgVar15 = new dwg("SFIXED64", 14, 14, 1, uzgVar3);
        dwg dwgVar16 = new dwg("SINT32", 15, 15, 1, uzgVar4);
        dwg dwgVar17 = new dwg("SINT64", 16, 16, 1, uzgVar3);
        dwg dwgVar18 = new dwg("GROUP", 17, 17, 1, uzgVar7);
        dwg dwgVar19 = new dwg("DOUBLE_LIST", 18, 18, 2, uzgVar);
        dwg dwgVar20 = new dwg("FLOAT_LIST", 19, 19, 2, uzgVar2);
        dwg dwgVar21 = new dwg("INT64_LIST", 20, 20, 2, uzgVar3);
        dwg dwgVar22 = new dwg("UINT64_LIST", 21, 21, 2, uzgVar3);
        dwg dwgVar23 = new dwg("INT32_LIST", 22, 22, 2, uzgVar4);
        dwg dwgVar24 = new dwg("FIXED64_LIST", 23, 23, 2, uzgVar3);
        dwg dwgVar25 = new dwg("FIXED32_LIST", 24, 24, 2, uzgVar4);
        dwg dwgVar26 = new dwg("BOOL_LIST", 25, 25, 2, uzgVar5);
        dwg dwgVar27 = new dwg("STRING_LIST", 26, 26, 2, uzgVar6);
        dwg dwgVar28 = new dwg("MESSAGE_LIST", 27, 27, 2, uzgVar7);
        dwg dwgVar29 = new dwg("BYTES_LIST", 28, 28, 2, uzgVar8);
        dwg dwgVar30 = new dwg("UINT32_LIST", 29, 29, 2, uzgVar4);
        dwg dwgVar31 = new dwg("ENUM_LIST", 30, 30, 2, uzgVar9);
        dwg dwgVar32 = new dwg("SFIXED32_LIST", 31, 31, 2, uzgVar4);
        dwg dwgVar33 = new dwg("SFIXED64_LIST", 32, 32, 2, uzgVar3);
        dwg dwgVar34 = new dwg("SINT32_LIST", 33, 33, 2, uzgVar4);
        dwg dwgVar35 = new dwg("SINT64_LIST", 34, 34, 2, uzgVar3);
        dwg dwgVar36 = new dwg("DOUBLE_LIST_PACKED", 35, 35, 3, uzgVar);
        b = dwgVar36;
        dwg dwgVar37 = new dwg("FLOAT_LIST_PACKED", 36, 36, 3, uzgVar2);
        dwg dwgVar38 = new dwg("INT64_LIST_PACKED", 37, 37, 3, uzgVar3);
        dwg dwgVar39 = new dwg("UINT64_LIST_PACKED", 38, 38, 3, uzgVar3);
        dwg dwgVar40 = new dwg("INT32_LIST_PACKED", 39, 39, 3, uzgVar4);
        dwg dwgVar41 = new dwg("FIXED64_LIST_PACKED", 40, 40, 3, uzgVar3);
        dwg dwgVar42 = new dwg("FIXED32_LIST_PACKED", 41, 41, 3, uzgVar4);
        dwg dwgVar43 = new dwg("BOOL_LIST_PACKED", 42, 42, 3, uzgVar5);
        dwg dwgVar44 = new dwg("UINT32_LIST_PACKED", 43, 43, 3, uzgVar4);
        dwg dwgVar45 = new dwg("ENUM_LIST_PACKED", 44, 44, 3, uzgVar9);
        dwg dwgVar46 = new dwg("SFIXED32_LIST_PACKED", 45, 45, 3, uzgVar4);
        dwg dwgVar47 = new dwg("SFIXED64_LIST_PACKED", 46, 46, 3, uzgVar3);
        dwg dwgVar48 = new dwg("SINT32_LIST_PACKED", 47, 47, 3, uzgVar4);
        dwg dwgVar49 = new dwg("SINT64_LIST_PACKED", 48, 48, 3, uzgVar3);
        c = dwgVar49;
        e = new dwg[]{dwgVar, dwgVar2, dwgVar3, dwgVar4, dwgVar5, dwgVar6, dwgVar7, dwgVar8, dwgVar9, dwgVar10, dwgVar11, dwgVar12, dwgVar13, dwgVar14, dwgVar15, dwgVar16, dwgVar17, dwgVar18, dwgVar19, dwgVar20, dwgVar21, dwgVar22, dwgVar23, dwgVar24, dwgVar25, dwgVar26, dwgVar27, dwgVar28, dwgVar29, dwgVar30, dwgVar31, dwgVar32, dwgVar33, dwgVar34, dwgVar35, dwgVar36, dwgVar37, dwgVar38, dwgVar39, dwgVar40, dwgVar41, dwgVar42, dwgVar43, dwgVar44, dwgVar45, dwgVar46, dwgVar47, dwgVar48, dwgVar49, new dwg("GROUP_LIST", 49, 49, 2, uzgVar7), new dwg("MAP", 50, 50, 4, uzg.b)};
        dwg[] values = values();
        d = new dwg[values.length];
        for (dwg dwgVar50 : values) {
            d[dwgVar50.a] = dwgVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dwg(String str, int i, int i2, int i3, uzg uzgVar) {
        this.a = i2;
        int i4 = nwg.a[g09.F(i3)];
        if (i4 == 1) {
            Class cls = uzgVar.a;
        } else if (i4 == 2) {
            Class cls2 = uzgVar.a;
        }
        if (i3 == 1) {
            int i5 = nwg.b[uzgVar.ordinal()];
        }
    }

    public static dwg[] values() {
        return (dwg[]) e.clone();
    }
}
