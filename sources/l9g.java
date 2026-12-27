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
public final class l9g {
    public static final l9g b;
    public static final l9g c;
    public static final l9g[] d;
    public static final /* synthetic */ l9g[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    l9g EF0;

    static {
        geg gegVar = geg.f;
        l9g l9gVar = new l9g("DOUBLE", 0, 0, 1, gegVar);
        geg gegVar2 = geg.e;
        l9g l9gVar2 = new l9g("FLOAT", 1, 1, 1, gegVar2);
        geg gegVar3 = geg.d;
        l9g l9gVar3 = new l9g("INT64", 2, 2, 1, gegVar3);
        l9g l9gVar4 = new l9g("UINT64", 3, 3, 1, gegVar3);
        geg gegVar4 = geg.c;
        l9g l9gVar5 = new l9g("INT32", 4, 4, 1, gegVar4);
        l9g l9gVar6 = new l9g("FIXED64", 5, 5, 1, gegVar3);
        l9g l9gVar7 = new l9g("FIXED32", 6, 6, 1, gegVar4);
        geg gegVar5 = geg.h;
        l9g l9gVar8 = new l9g("BOOL", 7, 7, 1, gegVar5);
        geg gegVar6 = geg.n;
        l9g l9gVar9 = new l9g("STRING", 8, 8, 1, gegVar6);
        geg gegVar7 = geg.w;
        l9g l9gVar10 = new l9g("MESSAGE", 9, 9, 1, gegVar7);
        geg gegVar8 = geg.r;
        l9g l9gVar11 = new l9g("BYTES", 10, 10, 1, gegVar8);
        l9g l9gVar12 = new l9g("UINT32", 11, 11, 1, gegVar4);
        geg gegVar9 = geg.s;
        l9g l9gVar13 = new l9g("ENUM", 12, 12, 1, gegVar9);
        l9g l9gVar14 = new l9g("SFIXED32", 13, 13, 1, gegVar4);
        l9g l9gVar15 = new l9g("SFIXED64", 14, 14, 1, gegVar3);
        l9g l9gVar16 = new l9g("SINT32", 15, 15, 1, gegVar4);
        l9g l9gVar17 = new l9g("SINT64", 16, 16, 1, gegVar3);
        l9g l9gVar18 = new l9g("GROUP", 17, 17, 1, gegVar7);
        l9g l9gVar19 = new l9g("DOUBLE_LIST", 18, 18, 2, gegVar);
        l9g l9gVar20 = new l9g("FLOAT_LIST", 19, 19, 2, gegVar2);
        l9g l9gVar21 = new l9g("INT64_LIST", 20, 20, 2, gegVar3);
        l9g l9gVar22 = new l9g("UINT64_LIST", 21, 21, 2, gegVar3);
        l9g l9gVar23 = new l9g("INT32_LIST", 22, 22, 2, gegVar4);
        l9g l9gVar24 = new l9g("FIXED64_LIST", 23, 23, 2, gegVar3);
        l9g l9gVar25 = new l9g("FIXED32_LIST", 24, 24, 2, gegVar4);
        l9g l9gVar26 = new l9g("BOOL_LIST", 25, 25, 2, gegVar5);
        l9g l9gVar27 = new l9g("STRING_LIST", 26, 26, 2, gegVar6);
        l9g l9gVar28 = new l9g("MESSAGE_LIST", 27, 27, 2, gegVar7);
        l9g l9gVar29 = new l9g("BYTES_LIST", 28, 28, 2, gegVar8);
        l9g l9gVar30 = new l9g("UINT32_LIST", 29, 29, 2, gegVar4);
        l9g l9gVar31 = new l9g("ENUM_LIST", 30, 30, 2, gegVar9);
        l9g l9gVar32 = new l9g("SFIXED32_LIST", 31, 31, 2, gegVar4);
        l9g l9gVar33 = new l9g("SFIXED64_LIST", 32, 32, 2, gegVar3);
        l9g l9gVar34 = new l9g("SINT32_LIST", 33, 33, 2, gegVar4);
        l9g l9gVar35 = new l9g("SINT64_LIST", 34, 34, 2, gegVar3);
        l9g l9gVar36 = new l9g("DOUBLE_LIST_PACKED", 35, 35, 3, gegVar);
        b = l9gVar36;
        l9g l9gVar37 = new l9g("FLOAT_LIST_PACKED", 36, 36, 3, gegVar2);
        l9g l9gVar38 = new l9g("INT64_LIST_PACKED", 37, 37, 3, gegVar3);
        l9g l9gVar39 = new l9g("UINT64_LIST_PACKED", 38, 38, 3, gegVar3);
        l9g l9gVar40 = new l9g("INT32_LIST_PACKED", 39, 39, 3, gegVar4);
        l9g l9gVar41 = new l9g("FIXED64_LIST_PACKED", 40, 40, 3, gegVar3);
        l9g l9gVar42 = new l9g("FIXED32_LIST_PACKED", 41, 41, 3, gegVar4);
        l9g l9gVar43 = new l9g("BOOL_LIST_PACKED", 42, 42, 3, gegVar5);
        l9g l9gVar44 = new l9g("UINT32_LIST_PACKED", 43, 43, 3, gegVar4);
        l9g l9gVar45 = new l9g("ENUM_LIST_PACKED", 44, 44, 3, gegVar9);
        l9g l9gVar46 = new l9g("SFIXED32_LIST_PACKED", 45, 45, 3, gegVar4);
        l9g l9gVar47 = new l9g("SFIXED64_LIST_PACKED", 46, 46, 3, gegVar3);
        l9g l9gVar48 = new l9g("SINT32_LIST_PACKED", 47, 47, 3, gegVar4);
        l9g l9gVar49 = new l9g("SINT64_LIST_PACKED", 48, 48, 3, gegVar3);
        c = l9gVar49;
        e = new l9g[]{l9gVar, l9gVar2, l9gVar3, l9gVar4, l9gVar5, l9gVar6, l9gVar7, l9gVar8, l9gVar9, l9gVar10, l9gVar11, l9gVar12, l9gVar13, l9gVar14, l9gVar15, l9gVar16, l9gVar17, l9gVar18, l9gVar19, l9gVar20, l9gVar21, l9gVar22, l9gVar23, l9gVar24, l9gVar25, l9gVar26, l9gVar27, l9gVar28, l9gVar29, l9gVar30, l9gVar31, l9gVar32, l9gVar33, l9gVar34, l9gVar35, l9gVar36, l9gVar37, l9gVar38, l9gVar39, l9gVar40, l9gVar41, l9gVar42, l9gVar43, l9gVar44, l9gVar45, l9gVar46, l9gVar47, l9gVar48, l9gVar49, new l9g("GROUP_LIST", 49, 49, 2, gegVar7), new l9g("MAP", 50, 50, 4, geg.b)};
        l9g[] values = values();
        d = new l9g[values.length];
        for (l9g l9gVar50 : values) {
            d[l9gVar50.a] = l9gVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l9g(String str, int i, int i2, int i3, geg gegVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = gegVar.a;
        } else if (i4 == 3) {
            Class cls2 = gegVar.a;
        }
        if (i3 == 1) {
            geg gegVar2 = geg.b;
            gegVar.ordinal();
        }
    }

    public static l9g[] values() {
        return (l9g[]) e.clone();
    }
}
