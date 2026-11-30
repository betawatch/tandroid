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
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qb4 {
    public static final qb4 b;
    public static final qb4 c;
    public static final qb4[] d;
    public static final /* synthetic */ qb4[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    qb4 EF0;

    static {
        ew5 ew5Var = ew5.f;
        qb4 qb4Var = new qb4("DOUBLE", 0, 0, 1, ew5Var);
        ew5 ew5Var2 = ew5.e;
        qb4 qb4Var2 = new qb4("FLOAT", 1, 1, 1, ew5Var2);
        ew5 ew5Var3 = ew5.d;
        qb4 qb4Var3 = new qb4("INT64", 2, 2, 1, ew5Var3);
        qb4 qb4Var4 = new qb4("UINT64", 3, 3, 1, ew5Var3);
        ew5 ew5Var4 = ew5.c;
        qb4 qb4Var5 = new qb4("INT32", 4, 4, 1, ew5Var4);
        qb4 qb4Var6 = new qb4("FIXED64", 5, 5, 1, ew5Var3);
        qb4 qb4Var7 = new qb4("FIXED32", 6, 6, 1, ew5Var4);
        ew5 ew5Var5 = ew5.h;
        qb4 qb4Var8 = new qb4("BOOL", 7, 7, 1, ew5Var5);
        ew5 ew5Var6 = ew5.n;
        qb4 qb4Var9 = new qb4("STRING", 8, 8, 1, ew5Var6);
        ew5 ew5Var7 = ew5.w;
        qb4 qb4Var10 = new qb4("MESSAGE", 9, 9, 1, ew5Var7);
        ew5 ew5Var8 = ew5.r;
        qb4 qb4Var11 = new qb4("BYTES", 10, 10, 1, ew5Var8);
        qb4 qb4Var12 = new qb4("UINT32", 11, 11, 1, ew5Var4);
        ew5 ew5Var9 = ew5.s;
        qb4 qb4Var13 = new qb4("ENUM", 12, 12, 1, ew5Var9);
        qb4 qb4Var14 = new qb4("SFIXED32", 13, 13, 1, ew5Var4);
        qb4 qb4Var15 = new qb4("SFIXED64", 14, 14, 1, ew5Var3);
        qb4 qb4Var16 = new qb4("SINT32", 15, 15, 1, ew5Var4);
        qb4 qb4Var17 = new qb4("SINT64", 16, 16, 1, ew5Var3);
        qb4 qb4Var18 = new qb4("GROUP", 17, 17, 1, ew5Var7);
        qb4 qb4Var19 = new qb4("DOUBLE_LIST", 18, 18, 2, ew5Var);
        qb4 qb4Var20 = new qb4("FLOAT_LIST", 19, 19, 2, ew5Var2);
        qb4 qb4Var21 = new qb4("INT64_LIST", 20, 20, 2, ew5Var3);
        qb4 qb4Var22 = new qb4("UINT64_LIST", 21, 21, 2, ew5Var3);
        qb4 qb4Var23 = new qb4("INT32_LIST", 22, 22, 2, ew5Var4);
        qb4 qb4Var24 = new qb4("FIXED64_LIST", 23, 23, 2, ew5Var3);
        qb4 qb4Var25 = new qb4("FIXED32_LIST", 24, 24, 2, ew5Var4);
        qb4 qb4Var26 = new qb4("BOOL_LIST", 25, 25, 2, ew5Var5);
        qb4 qb4Var27 = new qb4("STRING_LIST", 26, 26, 2, ew5Var6);
        qb4 qb4Var28 = new qb4("MESSAGE_LIST", 27, 27, 2, ew5Var7);
        qb4 qb4Var29 = new qb4("BYTES_LIST", 28, 28, 2, ew5Var8);
        qb4 qb4Var30 = new qb4("UINT32_LIST", 29, 29, 2, ew5Var4);
        qb4 qb4Var31 = new qb4("ENUM_LIST", 30, 30, 2, ew5Var9);
        qb4 qb4Var32 = new qb4("SFIXED32_LIST", 31, 31, 2, ew5Var4);
        qb4 qb4Var33 = new qb4("SFIXED64_LIST", 32, 32, 2, ew5Var3);
        qb4 qb4Var34 = new qb4("SINT32_LIST", 33, 33, 2, ew5Var4);
        qb4 qb4Var35 = new qb4("SINT64_LIST", 34, 34, 2, ew5Var3);
        qb4 qb4Var36 = new qb4("DOUBLE_LIST_PACKED", 35, 35, 3, ew5Var);
        b = qb4Var36;
        qb4 qb4Var37 = new qb4("FLOAT_LIST_PACKED", 36, 36, 3, ew5Var2);
        qb4 qb4Var38 = new qb4("INT64_LIST_PACKED", 37, 37, 3, ew5Var3);
        qb4 qb4Var39 = new qb4("UINT64_LIST_PACKED", 38, 38, 3, ew5Var3);
        qb4 qb4Var40 = new qb4("INT32_LIST_PACKED", 39, 39, 3, ew5Var4);
        qb4 qb4Var41 = new qb4("FIXED64_LIST_PACKED", 40, 40, 3, ew5Var3);
        qb4 qb4Var42 = new qb4("FIXED32_LIST_PACKED", 41, 41, 3, ew5Var4);
        qb4 qb4Var43 = new qb4("BOOL_LIST_PACKED", 42, 42, 3, ew5Var5);
        qb4 qb4Var44 = new qb4("UINT32_LIST_PACKED", 43, 43, 3, ew5Var4);
        qb4 qb4Var45 = new qb4("ENUM_LIST_PACKED", 44, 44, 3, ew5Var9);
        qb4 qb4Var46 = new qb4("SFIXED32_LIST_PACKED", 45, 45, 3, ew5Var4);
        qb4 qb4Var47 = new qb4("SFIXED64_LIST_PACKED", 46, 46, 3, ew5Var3);
        qb4 qb4Var48 = new qb4("SINT32_LIST_PACKED", 47, 47, 3, ew5Var4);
        qb4 qb4Var49 = new qb4("SINT64_LIST_PACKED", 48, 48, 3, ew5Var3);
        c = qb4Var49;
        e = new qb4[]{qb4Var, qb4Var2, qb4Var3, qb4Var4, qb4Var5, qb4Var6, qb4Var7, qb4Var8, qb4Var9, qb4Var10, qb4Var11, qb4Var12, qb4Var13, qb4Var14, qb4Var15, qb4Var16, qb4Var17, qb4Var18, qb4Var19, qb4Var20, qb4Var21, qb4Var22, qb4Var23, qb4Var24, qb4Var25, qb4Var26, qb4Var27, qb4Var28, qb4Var29, qb4Var30, qb4Var31, qb4Var32, qb4Var33, qb4Var34, qb4Var35, qb4Var36, qb4Var37, qb4Var38, qb4Var39, qb4Var40, qb4Var41, qb4Var42, qb4Var43, qb4Var44, qb4Var45, qb4Var46, qb4Var47, qb4Var48, qb4Var49, new qb4("GROUP_LIST", 49, 49, 2, ew5Var7), new qb4("MAP", 50, 50, 4, ew5.b)};
        qb4[] values = values();
        d = new qb4[values.length];
        for (qb4 qb4Var50 : values) {
            d[qb4Var50.a] = qb4Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qb4(String str, int i, int i2, int i3, ew5 ew5Var) {
        this.a = i2;
        int F = km8.F(i3);
        if (F == 1) {
            Class cls = ew5Var.a;
        } else if (F == 3) {
            Class cls2 = ew5Var.a;
        }
        if (i3 == 1) {
            ew5Var.ordinal();
        }
    }

    public static qb4 valueOf(String str) {
        return (qb4) Enum.valueOf(qb4.class, str);
    }

    public static qb4[] values() {
        return (qb4[]) e.clone();
    }
}
