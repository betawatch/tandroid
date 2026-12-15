// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j64 {
    public static final j64 E;
    public static final /* synthetic */ j64[] F;
    public static final j64 a;
    public static final j64 b;
    public static final j64 c;
    public static final j64 d;
    public static final j64 e;
    public static final j64 f;
    public static final j64 h;
    public static final j64 n;
    public static final j64 r;
    public static final j64 s;
    public static final j64 w;
    public static final j64 x;
    public static final j64 y;

    static {
        j64 j64Var = new j64("ERROR_CORRECTION", 0);
        a = j64Var;
        j64 j64Var2 = new j64("CHARACTER_SET", 1);
        b = j64Var2;
        j64 j64Var3 = new j64("DATA_MATRIX_SHAPE", 2);
        j64 j64Var4 = new j64("DATA_MATRIX_COMPACT", 3);
        j64 j64Var5 = new j64("MIN_SIZE", 4);
        j64 j64Var6 = new j64("MAX_SIZE", 5);
        j64 j64Var7 = new j64("MARGIN", 6);
        c = j64Var7;
        j64 j64Var8 = new j64("PDF417_COMPACT", 7);
        d = j64Var8;
        j64 j64Var9 = new j64("PDF417_COMPACTION", 8);
        e = j64Var9;
        j64 j64Var10 = new j64("PDF417_DIMENSIONS", 9);
        f = j64Var10;
        j64 j64Var11 = new j64("PDF417_AUTO_ECI", 10);
        h = j64Var11;
        j64 j64Var12 = new j64("AZTEC_LAYERS", 11);
        n = j64Var12;
        j64 j64Var13 = new j64("QR_VERSION", 12);
        r = j64Var13;
        j64 j64Var14 = new j64("QR_MASK_PATTERN", 13);
        s = j64Var14;
        j64 j64Var15 = new j64("QR_COMPACT", 14);
        w = j64Var15;
        j64 j64Var16 = new j64("GS1_FORMAT", 15);
        x = j64Var16;
        j64 j64Var17 = new j64("FORCE_CODE_SET", 16);
        y = j64Var17;
        j64 j64Var18 = new j64("FORCE_C40", 17);
        j64 j64Var19 = new j64("CODE128_COMPACT", 18);
        E = j64Var19;
        F = new j64[]{j64Var, j64Var2, j64Var3, j64Var4, j64Var5, j64Var6, j64Var7, j64Var8, j64Var9, j64Var10, j64Var11, j64Var12, j64Var13, j64Var14, j64Var15, j64Var16, j64Var17, j64Var18, j64Var19};
    }

    public static j64 valueOf(String str) {
        return (j64) Enum.valueOf(j64.class, str);
    }

    public static j64[] values() {
        return (j64[]) F.clone();
    }
}
