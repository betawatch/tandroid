// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ha4 {
    public static final ha4 H;
    public static final /* synthetic */ ha4[] I;
    public static final ha4 a;
    public static final ha4 b;
    public static final ha4 c;
    public static final ha4 d;
    public static final ha4 e;
    public static final ha4 f;
    public static final ha4 h;
    public static final ha4 n;
    public static final ha4 r;
    public static final ha4 s;
    public static final ha4 w;
    public static final ha4 x;
    public static final ha4 y;

    static {
        ha4 ha4Var = new ha4("ERROR_CORRECTION", 0);
        a = ha4Var;
        ha4 ha4Var2 = new ha4("CHARACTER_SET", 1);
        b = ha4Var2;
        ha4 ha4Var3 = new ha4("DATA_MATRIX_SHAPE", 2);
        ha4 ha4Var4 = new ha4("DATA_MATRIX_COMPACT", 3);
        ha4 ha4Var5 = new ha4("MIN_SIZE", 4);
        ha4 ha4Var6 = new ha4("MAX_SIZE", 5);
        ha4 ha4Var7 = new ha4("MARGIN", 6);
        c = ha4Var7;
        ha4 ha4Var8 = new ha4("PDF417_COMPACT", 7);
        d = ha4Var8;
        ha4 ha4Var9 = new ha4("PDF417_COMPACTION", 8);
        e = ha4Var9;
        ha4 ha4Var10 = new ha4("PDF417_DIMENSIONS", 9);
        f = ha4Var10;
        ha4 ha4Var11 = new ha4("PDF417_AUTO_ECI", 10);
        h = ha4Var11;
        ha4 ha4Var12 = new ha4("AZTEC_LAYERS", 11);
        n = ha4Var12;
        ha4 ha4Var13 = new ha4("QR_VERSION", 12);
        r = ha4Var13;
        ha4 ha4Var14 = new ha4("QR_MASK_PATTERN", 13);
        s = ha4Var14;
        ha4 ha4Var15 = new ha4("QR_COMPACT", 14);
        w = ha4Var15;
        ha4 ha4Var16 = new ha4("GS1_FORMAT", 15);
        x = ha4Var16;
        ha4 ha4Var17 = new ha4("FORCE_CODE_SET", 16);
        y = ha4Var17;
        ha4 ha4Var18 = new ha4("FORCE_C40", 17);
        ha4 ha4Var19 = new ha4("CODE128_COMPACT", 18);
        H = ha4Var19;
        I = new ha4[]{ha4Var, ha4Var2, ha4Var3, ha4Var4, ha4Var5, ha4Var6, ha4Var7, ha4Var8, ha4Var9, ha4Var10, ha4Var11, ha4Var12, ha4Var13, ha4Var14, ha4Var15, ha4Var16, ha4Var17, ha4Var18, ha4Var19};
    }

    public static ha4 valueOf(String str) {
        return (ha4) Enum.valueOf(ha4.class, str);
    }

    public static ha4[] values() {
        return (ha4[]) I.clone();
    }
}
