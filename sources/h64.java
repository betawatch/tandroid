// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class h64 {
    public static final h64 E;
    public static final /* synthetic */ h64[] F;
    public static final h64 a;
    public static final h64 b;
    public static final h64 c;
    public static final h64 d;
    public static final h64 e;
    public static final h64 f;
    public static final h64 h;
    public static final h64 n;
    public static final h64 r;
    public static final h64 s;
    public static final h64 w;
    public static final h64 x;
    public static final h64 y;

    static {
        h64 h64Var = new h64("ERROR_CORRECTION", 0);
        a = h64Var;
        h64 h64Var2 = new h64("CHARACTER_SET", 1);
        b = h64Var2;
        h64 h64Var3 = new h64("DATA_MATRIX_SHAPE", 2);
        h64 h64Var4 = new h64("DATA_MATRIX_COMPACT", 3);
        h64 h64Var5 = new h64("MIN_SIZE", 4);
        h64 h64Var6 = new h64("MAX_SIZE", 5);
        h64 h64Var7 = new h64("MARGIN", 6);
        c = h64Var7;
        h64 h64Var8 = new h64("PDF417_COMPACT", 7);
        d = h64Var8;
        h64 h64Var9 = new h64("PDF417_COMPACTION", 8);
        e = h64Var9;
        h64 h64Var10 = new h64("PDF417_DIMENSIONS", 9);
        f = h64Var10;
        h64 h64Var11 = new h64("PDF417_AUTO_ECI", 10);
        h = h64Var11;
        h64 h64Var12 = new h64("AZTEC_LAYERS", 11);
        n = h64Var12;
        h64 h64Var13 = new h64("QR_VERSION", 12);
        r = h64Var13;
        h64 h64Var14 = new h64("QR_MASK_PATTERN", 13);
        s = h64Var14;
        h64 h64Var15 = new h64("QR_COMPACT", 14);
        w = h64Var15;
        h64 h64Var16 = new h64("GS1_FORMAT", 15);
        x = h64Var16;
        h64 h64Var17 = new h64("FORCE_CODE_SET", 16);
        y = h64Var17;
        h64 h64Var18 = new h64("FORCE_C40", 17);
        h64 h64Var19 = new h64("CODE128_COMPACT", 18);
        E = h64Var19;
        F = new h64[]{h64Var, h64Var2, h64Var3, h64Var4, h64Var5, h64Var6, h64Var7, h64Var8, h64Var9, h64Var10, h64Var11, h64Var12, h64Var13, h64Var14, h64Var15, h64Var16, h64Var17, h64Var18, h64Var19};
    }

    public static h64 valueOf(String str) {
        return (h64) Enum.valueOf(h64.class, str);
    }

    public static h64[] values() {
        return (h64[]) F.clone();
    }
}
