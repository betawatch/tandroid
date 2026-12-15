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
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class luf {
    public static final luf b;
    public static final luf c;
    public static final luf[] d;
    public static final /* synthetic */ luf[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    luf EF0;

    static {
        gvf gvfVar = gvf.f;
        luf lufVar = new luf("DOUBLE", 0, 0, 1, gvfVar);
        gvf gvfVar2 = gvf.e;
        luf lufVar2 = new luf("FLOAT", 1, 1, 1, gvfVar2);
        gvf gvfVar3 = gvf.d;
        luf lufVar3 = new luf("INT64", 2, 2, 1, gvfVar3);
        luf lufVar4 = new luf("UINT64", 3, 3, 1, gvfVar3);
        gvf gvfVar4 = gvf.c;
        luf lufVar5 = new luf("INT32", 4, 4, 1, gvfVar4);
        luf lufVar6 = new luf("FIXED64", 5, 5, 1, gvfVar3);
        luf lufVar7 = new luf("FIXED32", 6, 6, 1, gvfVar4);
        gvf gvfVar5 = gvf.h;
        luf lufVar8 = new luf("BOOL", 7, 7, 1, gvfVar5);
        gvf gvfVar6 = gvf.n;
        luf lufVar9 = new luf("STRING", 8, 8, 1, gvfVar6);
        gvf gvfVar7 = gvf.w;
        luf lufVar10 = new luf("MESSAGE", 9, 9, 1, gvfVar7);
        gvf gvfVar8 = gvf.r;
        luf lufVar11 = new luf("BYTES", 10, 10, 1, gvfVar8);
        luf lufVar12 = new luf("UINT32", 11, 11, 1, gvfVar4);
        gvf gvfVar9 = gvf.s;
        luf lufVar13 = new luf("ENUM", 12, 12, 1, gvfVar9);
        luf lufVar14 = new luf("SFIXED32", 13, 13, 1, gvfVar4);
        luf lufVar15 = new luf("SFIXED64", 14, 14, 1, gvfVar3);
        luf lufVar16 = new luf("SINT32", 15, 15, 1, gvfVar4);
        luf lufVar17 = new luf("SINT64", 16, 16, 1, gvfVar3);
        luf lufVar18 = new luf("GROUP", 17, 17, 1, gvfVar7);
        luf lufVar19 = new luf("DOUBLE_LIST", 18, 18, 2, gvfVar);
        luf lufVar20 = new luf("FLOAT_LIST", 19, 19, 2, gvfVar2);
        luf lufVar21 = new luf("INT64_LIST", 20, 20, 2, gvfVar3);
        luf lufVar22 = new luf("UINT64_LIST", 21, 21, 2, gvfVar3);
        luf lufVar23 = new luf("INT32_LIST", 22, 22, 2, gvfVar4);
        luf lufVar24 = new luf("FIXED64_LIST", 23, 23, 2, gvfVar3);
        luf lufVar25 = new luf("FIXED32_LIST", 24, 24, 2, gvfVar4);
        luf lufVar26 = new luf("BOOL_LIST", 25, 25, 2, gvfVar5);
        luf lufVar27 = new luf("STRING_LIST", 26, 26, 2, gvfVar6);
        luf lufVar28 = new luf("MESSAGE_LIST", 27, 27, 2, gvfVar7);
        luf lufVar29 = new luf("BYTES_LIST", 28, 28, 2, gvfVar8);
        luf lufVar30 = new luf("UINT32_LIST", 29, 29, 2, gvfVar4);
        luf lufVar31 = new luf("ENUM_LIST", 30, 30, 2, gvfVar9);
        luf lufVar32 = new luf("SFIXED32_LIST", 31, 31, 2, gvfVar4);
        luf lufVar33 = new luf("SFIXED64_LIST", 32, 32, 2, gvfVar3);
        luf lufVar34 = new luf("SINT32_LIST", 33, 33, 2, gvfVar4);
        luf lufVar35 = new luf("SINT64_LIST", 34, 34, 2, gvfVar3);
        luf lufVar36 = new luf("DOUBLE_LIST_PACKED", 35, 35, 3, gvfVar);
        b = lufVar36;
        luf lufVar37 = new luf("FLOAT_LIST_PACKED", 36, 36, 3, gvfVar2);
        luf lufVar38 = new luf("INT64_LIST_PACKED", 37, 37, 3, gvfVar3);
        luf lufVar39 = new luf("UINT64_LIST_PACKED", 38, 38, 3, gvfVar3);
        luf lufVar40 = new luf("INT32_LIST_PACKED", 39, 39, 3, gvfVar4);
        luf lufVar41 = new luf("FIXED64_LIST_PACKED", 40, 40, 3, gvfVar3);
        luf lufVar42 = new luf("FIXED32_LIST_PACKED", 41, 41, 3, gvfVar4);
        luf lufVar43 = new luf("BOOL_LIST_PACKED", 42, 42, 3, gvfVar5);
        luf lufVar44 = new luf("UINT32_LIST_PACKED", 43, 43, 3, gvfVar4);
        luf lufVar45 = new luf("ENUM_LIST_PACKED", 44, 44, 3, gvfVar9);
        luf lufVar46 = new luf("SFIXED32_LIST_PACKED", 45, 45, 3, gvfVar4);
        luf lufVar47 = new luf("SFIXED64_LIST_PACKED", 46, 46, 3, gvfVar3);
        luf lufVar48 = new luf("SINT32_LIST_PACKED", 47, 47, 3, gvfVar4);
        luf lufVar49 = new luf("SINT64_LIST_PACKED", 48, 48, 3, gvfVar3);
        c = lufVar49;
        e = new luf[]{lufVar, lufVar2, lufVar3, lufVar4, lufVar5, lufVar6, lufVar7, lufVar8, lufVar9, lufVar10, lufVar11, lufVar12, lufVar13, lufVar14, lufVar15, lufVar16, lufVar17, lufVar18, lufVar19, lufVar20, lufVar21, lufVar22, lufVar23, lufVar24, lufVar25, lufVar26, lufVar27, lufVar28, lufVar29, lufVar30, lufVar31, lufVar32, lufVar33, lufVar34, lufVar35, lufVar36, lufVar37, lufVar38, lufVar39, lufVar40, lufVar41, lufVar42, lufVar43, lufVar44, lufVar45, lufVar46, lufVar47, lufVar48, lufVar49, new luf("GROUP_LIST", 49, 49, 2, gvfVar7), new luf("MAP", 50, 50, 4, gvf.b)};
        luf[] values = values();
        d = new luf[values.length];
        for (luf lufVar50 : values) {
            d[lufVar50.a] = lufVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public luf(String str, int i, int i2, int i3, gvf gvfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = gvfVar.a;
        } else if (i4 == 3) {
            Class cls2 = gvfVar.a;
        }
        if (i3 == 1) {
            gvf gvfVar2 = gvf.b;
            gvfVar.ordinal();
        }
    }

    public static luf[] values() {
        return (luf[]) e.clone();
    }
}
