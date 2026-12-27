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
public final class dj4 {
    public static final dj4 b;
    public static final dj4 c;
    public static final dj4[] d;
    public static final /* synthetic */ dj4[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    dj4 EF0;

    static {
        w76 w76Var = w76.f;
        dj4 dj4Var = new dj4("DOUBLE", 0, 0, 1, w76Var);
        w76 w76Var2 = w76.e;
        dj4 dj4Var2 = new dj4("FLOAT", 1, 1, 1, w76Var2);
        w76 w76Var3 = w76.d;
        dj4 dj4Var3 = new dj4("INT64", 2, 2, 1, w76Var3);
        dj4 dj4Var4 = new dj4("UINT64", 3, 3, 1, w76Var3);
        w76 w76Var4 = w76.c;
        dj4 dj4Var5 = new dj4("INT32", 4, 4, 1, w76Var4);
        dj4 dj4Var6 = new dj4("FIXED64", 5, 5, 1, w76Var3);
        dj4 dj4Var7 = new dj4("FIXED32", 6, 6, 1, w76Var4);
        w76 w76Var5 = w76.h;
        dj4 dj4Var8 = new dj4("BOOL", 7, 7, 1, w76Var5);
        w76 w76Var6 = w76.n;
        dj4 dj4Var9 = new dj4("STRING", 8, 8, 1, w76Var6);
        w76 w76Var7 = w76.w;
        dj4 dj4Var10 = new dj4("MESSAGE", 9, 9, 1, w76Var7);
        w76 w76Var8 = w76.r;
        dj4 dj4Var11 = new dj4("BYTES", 10, 10, 1, w76Var8);
        dj4 dj4Var12 = new dj4("UINT32", 11, 11, 1, w76Var4);
        w76 w76Var9 = w76.s;
        dj4 dj4Var13 = new dj4("ENUM", 12, 12, 1, w76Var9);
        dj4 dj4Var14 = new dj4("SFIXED32", 13, 13, 1, w76Var4);
        dj4 dj4Var15 = new dj4("SFIXED64", 14, 14, 1, w76Var3);
        dj4 dj4Var16 = new dj4("SINT32", 15, 15, 1, w76Var4);
        dj4 dj4Var17 = new dj4("SINT64", 16, 16, 1, w76Var3);
        dj4 dj4Var18 = new dj4("GROUP", 17, 17, 1, w76Var7);
        dj4 dj4Var19 = new dj4("DOUBLE_LIST", 18, 18, 2, w76Var);
        dj4 dj4Var20 = new dj4("FLOAT_LIST", 19, 19, 2, w76Var2);
        dj4 dj4Var21 = new dj4("INT64_LIST", 20, 20, 2, w76Var3);
        dj4 dj4Var22 = new dj4("UINT64_LIST", 21, 21, 2, w76Var3);
        dj4 dj4Var23 = new dj4("INT32_LIST", 22, 22, 2, w76Var4);
        dj4 dj4Var24 = new dj4("FIXED64_LIST", 23, 23, 2, w76Var3);
        dj4 dj4Var25 = new dj4("FIXED32_LIST", 24, 24, 2, w76Var4);
        dj4 dj4Var26 = new dj4("BOOL_LIST", 25, 25, 2, w76Var5);
        dj4 dj4Var27 = new dj4("STRING_LIST", 26, 26, 2, w76Var6);
        dj4 dj4Var28 = new dj4("MESSAGE_LIST", 27, 27, 2, w76Var7);
        dj4 dj4Var29 = new dj4("BYTES_LIST", 28, 28, 2, w76Var8);
        dj4 dj4Var30 = new dj4("UINT32_LIST", 29, 29, 2, w76Var4);
        dj4 dj4Var31 = new dj4("ENUM_LIST", 30, 30, 2, w76Var9);
        dj4 dj4Var32 = new dj4("SFIXED32_LIST", 31, 31, 2, w76Var4);
        dj4 dj4Var33 = new dj4("SFIXED64_LIST", 32, 32, 2, w76Var3);
        dj4 dj4Var34 = new dj4("SINT32_LIST", 33, 33, 2, w76Var4);
        dj4 dj4Var35 = new dj4("SINT64_LIST", 34, 34, 2, w76Var3);
        dj4 dj4Var36 = new dj4("DOUBLE_LIST_PACKED", 35, 35, 3, w76Var);
        b = dj4Var36;
        dj4 dj4Var37 = new dj4("FLOAT_LIST_PACKED", 36, 36, 3, w76Var2);
        dj4 dj4Var38 = new dj4("INT64_LIST_PACKED", 37, 37, 3, w76Var3);
        dj4 dj4Var39 = new dj4("UINT64_LIST_PACKED", 38, 38, 3, w76Var3);
        dj4 dj4Var40 = new dj4("INT32_LIST_PACKED", 39, 39, 3, w76Var4);
        dj4 dj4Var41 = new dj4("FIXED64_LIST_PACKED", 40, 40, 3, w76Var3);
        dj4 dj4Var42 = new dj4("FIXED32_LIST_PACKED", 41, 41, 3, w76Var4);
        dj4 dj4Var43 = new dj4("BOOL_LIST_PACKED", 42, 42, 3, w76Var5);
        dj4 dj4Var44 = new dj4("UINT32_LIST_PACKED", 43, 43, 3, w76Var4);
        dj4 dj4Var45 = new dj4("ENUM_LIST_PACKED", 44, 44, 3, w76Var9);
        dj4 dj4Var46 = new dj4("SFIXED32_LIST_PACKED", 45, 45, 3, w76Var4);
        dj4 dj4Var47 = new dj4("SFIXED64_LIST_PACKED", 46, 46, 3, w76Var3);
        dj4 dj4Var48 = new dj4("SINT32_LIST_PACKED", 47, 47, 3, w76Var4);
        dj4 dj4Var49 = new dj4("SINT64_LIST_PACKED", 48, 48, 3, w76Var3);
        c = dj4Var49;
        e = new dj4[]{dj4Var, dj4Var2, dj4Var3, dj4Var4, dj4Var5, dj4Var6, dj4Var7, dj4Var8, dj4Var9, dj4Var10, dj4Var11, dj4Var12, dj4Var13, dj4Var14, dj4Var15, dj4Var16, dj4Var17, dj4Var18, dj4Var19, dj4Var20, dj4Var21, dj4Var22, dj4Var23, dj4Var24, dj4Var25, dj4Var26, dj4Var27, dj4Var28, dj4Var29, dj4Var30, dj4Var31, dj4Var32, dj4Var33, dj4Var34, dj4Var35, dj4Var36, dj4Var37, dj4Var38, dj4Var39, dj4Var40, dj4Var41, dj4Var42, dj4Var43, dj4Var44, dj4Var45, dj4Var46, dj4Var47, dj4Var48, dj4Var49, new dj4("GROUP_LIST", 49, 49, 2, w76Var7), new dj4("MAP", 50, 50, 4, w76.b)};
        dj4[] values = values();
        d = new dj4[values.length];
        for (dj4 dj4Var50 : values) {
            d[dj4Var50.a] = dj4Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dj4(String str, int i, int i2, int i3, w76 w76Var) {
        this.a = i2;
        int F = g09.F(i3);
        if (F == 1) {
            Class cls = w76Var.a;
        } else if (F == 3) {
            Class cls2 = w76Var.a;
        }
        if (i3 == 1) {
            w76Var.ordinal();
        }
    }

    public static dj4 valueOf(String str) {
        return (dj4) Enum.valueOf(dj4.class, str);
    }

    public static dj4[] values() {
        return (dj4[]) e.clone();
    }
}
