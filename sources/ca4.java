// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ca4 {
    public static final ca4 H;
    public static final /* synthetic */ ca4[] I;
    public static final ca4 a;
    public static final ca4 b;
    public static final ca4 c;
    public static final ca4 d;
    public static final ca4 e;
    public static final ca4 f;
    public static final ca4 h;
    public static final ca4 n;
    public static final ca4 r;
    public static final ca4 s;
    public static final ca4 w;
    public static final ca4 x;
    public static final ca4 y;

    static {
        ca4 ca4Var = new ca4("ERROR_CORRECTION", 0);
        a = ca4Var;
        ca4 ca4Var2 = new ca4("CHARACTER_SET", 1);
        b = ca4Var2;
        ca4 ca4Var3 = new ca4("DATA_MATRIX_SHAPE", 2);
        ca4 ca4Var4 = new ca4("DATA_MATRIX_COMPACT", 3);
        ca4 ca4Var5 = new ca4("MIN_SIZE", 4);
        ca4 ca4Var6 = new ca4("MAX_SIZE", 5);
        ca4 ca4Var7 = new ca4("MARGIN", 6);
        c = ca4Var7;
        ca4 ca4Var8 = new ca4("PDF417_COMPACT", 7);
        d = ca4Var8;
        ca4 ca4Var9 = new ca4("PDF417_COMPACTION", 8);
        e = ca4Var9;
        ca4 ca4Var10 = new ca4("PDF417_DIMENSIONS", 9);
        f = ca4Var10;
        ca4 ca4Var11 = new ca4("PDF417_AUTO_ECI", 10);
        h = ca4Var11;
        ca4 ca4Var12 = new ca4("AZTEC_LAYERS", 11);
        n = ca4Var12;
        ca4 ca4Var13 = new ca4("QR_VERSION", 12);
        r = ca4Var13;
        ca4 ca4Var14 = new ca4("QR_MASK_PATTERN", 13);
        s = ca4Var14;
        ca4 ca4Var15 = new ca4("QR_COMPACT", 14);
        w = ca4Var15;
        ca4 ca4Var16 = new ca4("GS1_FORMAT", 15);
        x = ca4Var16;
        ca4 ca4Var17 = new ca4("FORCE_CODE_SET", 16);
        y = ca4Var17;
        ca4 ca4Var18 = new ca4("FORCE_C40", 17);
        ca4 ca4Var19 = new ca4("CODE128_COMPACT", 18);
        H = ca4Var19;
        I = new ca4[]{ca4Var, ca4Var2, ca4Var3, ca4Var4, ca4Var5, ca4Var6, ca4Var7, ca4Var8, ca4Var9, ca4Var10, ca4Var11, ca4Var12, ca4Var13, ca4Var14, ca4Var15, ca4Var16, ca4Var17, ca4Var18, ca4Var19};
    }

    public static ca4 valueOf(String str) {
        return (ca4) Enum.valueOf(ca4.class, str);
    }

    public static ca4[] values() {
        return (ca4[]) I.clone();
    }
}
