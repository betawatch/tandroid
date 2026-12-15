// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g64 {
    public static final g64 E;
    public static final /* synthetic */ g64[] F;
    public static final g64 a;
    public static final g64 b;
    public static final g64 c;
    public static final g64 d;
    public static final g64 e;
    public static final g64 f;
    public static final g64 h;
    public static final g64 n;
    public static final g64 r;
    public static final g64 s;
    public static final g64 w;
    public static final g64 x;
    public static final g64 y;

    static {
        g64 g64Var = new g64("ERROR_CORRECTION", 0);
        a = g64Var;
        g64 g64Var2 = new g64("CHARACTER_SET", 1);
        b = g64Var2;
        g64 g64Var3 = new g64("DATA_MATRIX_SHAPE", 2);
        g64 g64Var4 = new g64("DATA_MATRIX_COMPACT", 3);
        g64 g64Var5 = new g64("MIN_SIZE", 4);
        g64 g64Var6 = new g64("MAX_SIZE", 5);
        g64 g64Var7 = new g64("MARGIN", 6);
        c = g64Var7;
        g64 g64Var8 = new g64("PDF417_COMPACT", 7);
        d = g64Var8;
        g64 g64Var9 = new g64("PDF417_COMPACTION", 8);
        e = g64Var9;
        g64 g64Var10 = new g64("PDF417_DIMENSIONS", 9);
        f = g64Var10;
        g64 g64Var11 = new g64("PDF417_AUTO_ECI", 10);
        h = g64Var11;
        g64 g64Var12 = new g64("AZTEC_LAYERS", 11);
        n = g64Var12;
        g64 g64Var13 = new g64("QR_VERSION", 12);
        r = g64Var13;
        g64 g64Var14 = new g64("QR_MASK_PATTERN", 13);
        s = g64Var14;
        g64 g64Var15 = new g64("QR_COMPACT", 14);
        w = g64Var15;
        g64 g64Var16 = new g64("GS1_FORMAT", 15);
        x = g64Var16;
        g64 g64Var17 = new g64("FORCE_CODE_SET", 16);
        y = g64Var17;
        g64 g64Var18 = new g64("FORCE_C40", 17);
        g64 g64Var19 = new g64("CODE128_COMPACT", 18);
        E = g64Var19;
        F = new g64[]{g64Var, g64Var2, g64Var3, g64Var4, g64Var5, g64Var6, g64Var7, g64Var8, g64Var9, g64Var10, g64Var11, g64Var12, g64Var13, g64Var14, g64Var15, g64Var16, g64Var17, g64Var18, g64Var19};
    }

    public static g64 valueOf(String str) {
        return (g64) Enum.valueOf(g64.class, str);
    }

    public static g64[] values() {
        return (g64[]) F.clone();
    }
}
