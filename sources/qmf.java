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
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qmf {
    public static final qmf b;
    public static final qmf c;
    public static final qmf[] d;
    public static final /* synthetic */ qmf[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    qmf EF0;

    static {
        lnf lnfVar = lnf.f;
        qmf qmfVar = new qmf("DOUBLE", 0, 0, 1, lnfVar);
        lnf lnfVar2 = lnf.e;
        qmf qmfVar2 = new qmf("FLOAT", 1, 1, 1, lnfVar2);
        lnf lnfVar3 = lnf.d;
        qmf qmfVar3 = new qmf("INT64", 2, 2, 1, lnfVar3);
        qmf qmfVar4 = new qmf("UINT64", 3, 3, 1, lnfVar3);
        lnf lnfVar4 = lnf.c;
        qmf qmfVar5 = new qmf("INT32", 4, 4, 1, lnfVar4);
        qmf qmfVar6 = new qmf("FIXED64", 5, 5, 1, lnfVar3);
        qmf qmfVar7 = new qmf("FIXED32", 6, 6, 1, lnfVar4);
        lnf lnfVar5 = lnf.h;
        qmf qmfVar8 = new qmf("BOOL", 7, 7, 1, lnfVar5);
        lnf lnfVar6 = lnf.n;
        qmf qmfVar9 = new qmf("STRING", 8, 8, 1, lnfVar6);
        lnf lnfVar7 = lnf.w;
        qmf qmfVar10 = new qmf("MESSAGE", 9, 9, 1, lnfVar7);
        lnf lnfVar8 = lnf.r;
        qmf qmfVar11 = new qmf("BYTES", 10, 10, 1, lnfVar8);
        qmf qmfVar12 = new qmf("UINT32", 11, 11, 1, lnfVar4);
        lnf lnfVar9 = lnf.s;
        qmf qmfVar13 = new qmf("ENUM", 12, 12, 1, lnfVar9);
        qmf qmfVar14 = new qmf("SFIXED32", 13, 13, 1, lnfVar4);
        qmf qmfVar15 = new qmf("SFIXED64", 14, 14, 1, lnfVar3);
        qmf qmfVar16 = new qmf("SINT32", 15, 15, 1, lnfVar4);
        qmf qmfVar17 = new qmf("SINT64", 16, 16, 1, lnfVar3);
        qmf qmfVar18 = new qmf("GROUP", 17, 17, 1, lnfVar7);
        qmf qmfVar19 = new qmf("DOUBLE_LIST", 18, 18, 2, lnfVar);
        qmf qmfVar20 = new qmf("FLOAT_LIST", 19, 19, 2, lnfVar2);
        qmf qmfVar21 = new qmf("INT64_LIST", 20, 20, 2, lnfVar3);
        qmf qmfVar22 = new qmf("UINT64_LIST", 21, 21, 2, lnfVar3);
        qmf qmfVar23 = new qmf("INT32_LIST", 22, 22, 2, lnfVar4);
        qmf qmfVar24 = new qmf("FIXED64_LIST", 23, 23, 2, lnfVar3);
        qmf qmfVar25 = new qmf("FIXED32_LIST", 24, 24, 2, lnfVar4);
        qmf qmfVar26 = new qmf("BOOL_LIST", 25, 25, 2, lnfVar5);
        qmf qmfVar27 = new qmf("STRING_LIST", 26, 26, 2, lnfVar6);
        qmf qmfVar28 = new qmf("MESSAGE_LIST", 27, 27, 2, lnfVar7);
        qmf qmfVar29 = new qmf("BYTES_LIST", 28, 28, 2, lnfVar8);
        qmf qmfVar30 = new qmf("UINT32_LIST", 29, 29, 2, lnfVar4);
        qmf qmfVar31 = new qmf("ENUM_LIST", 30, 30, 2, lnfVar9);
        qmf qmfVar32 = new qmf("SFIXED32_LIST", 31, 31, 2, lnfVar4);
        qmf qmfVar33 = new qmf("SFIXED64_LIST", 32, 32, 2, lnfVar3);
        qmf qmfVar34 = new qmf("SINT32_LIST", 33, 33, 2, lnfVar4);
        qmf qmfVar35 = new qmf("SINT64_LIST", 34, 34, 2, lnfVar3);
        qmf qmfVar36 = new qmf("DOUBLE_LIST_PACKED", 35, 35, 3, lnfVar);
        b = qmfVar36;
        qmf qmfVar37 = new qmf("FLOAT_LIST_PACKED", 36, 36, 3, lnfVar2);
        qmf qmfVar38 = new qmf("INT64_LIST_PACKED", 37, 37, 3, lnfVar3);
        qmf qmfVar39 = new qmf("UINT64_LIST_PACKED", 38, 38, 3, lnfVar3);
        qmf qmfVar40 = new qmf("INT32_LIST_PACKED", 39, 39, 3, lnfVar4);
        qmf qmfVar41 = new qmf("FIXED64_LIST_PACKED", 40, 40, 3, lnfVar3);
        qmf qmfVar42 = new qmf("FIXED32_LIST_PACKED", 41, 41, 3, lnfVar4);
        qmf qmfVar43 = new qmf("BOOL_LIST_PACKED", 42, 42, 3, lnfVar5);
        qmf qmfVar44 = new qmf("UINT32_LIST_PACKED", 43, 43, 3, lnfVar4);
        qmf qmfVar45 = new qmf("ENUM_LIST_PACKED", 44, 44, 3, lnfVar9);
        qmf qmfVar46 = new qmf("SFIXED32_LIST_PACKED", 45, 45, 3, lnfVar4);
        qmf qmfVar47 = new qmf("SFIXED64_LIST_PACKED", 46, 46, 3, lnfVar3);
        qmf qmfVar48 = new qmf("SINT32_LIST_PACKED", 47, 47, 3, lnfVar4);
        qmf qmfVar49 = new qmf("SINT64_LIST_PACKED", 48, 48, 3, lnfVar3);
        c = qmfVar49;
        e = new qmf[]{qmfVar, qmfVar2, qmfVar3, qmfVar4, qmfVar5, qmfVar6, qmfVar7, qmfVar8, qmfVar9, qmfVar10, qmfVar11, qmfVar12, qmfVar13, qmfVar14, qmfVar15, qmfVar16, qmfVar17, qmfVar18, qmfVar19, qmfVar20, qmfVar21, qmfVar22, qmfVar23, qmfVar24, qmfVar25, qmfVar26, qmfVar27, qmfVar28, qmfVar29, qmfVar30, qmfVar31, qmfVar32, qmfVar33, qmfVar34, qmfVar35, qmfVar36, qmfVar37, qmfVar38, qmfVar39, qmfVar40, qmfVar41, qmfVar42, qmfVar43, qmfVar44, qmfVar45, qmfVar46, qmfVar47, qmfVar48, qmfVar49, new qmf("GROUP_LIST", 49, 49, 2, lnfVar7), new qmf("MAP", 50, 50, 4, lnf.b)};
        qmf[] values = values();
        d = new qmf[values.length];
        for (qmf qmfVar50 : values) {
            d[qmfVar50.a] = qmfVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qmf(String str, int i, int i2, int i3, lnf lnfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = lnfVar.a;
        } else if (i4 == 3) {
            Class cls2 = lnfVar.a;
        }
        if (i3 == 1) {
            lnf lnfVar2 = lnf.b;
            lnfVar.ordinal();
        }
    }

    public static qmf[] values() {
        return (qmf[]) e.clone();
    }
}
