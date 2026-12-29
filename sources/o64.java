// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o64 {
    public static final o64 H;
    public static final /* synthetic */ o64[] I;
    public static final o64 a;
    public static final o64 b;
    public static final o64 c;
    public static final o64 d;
    public static final o64 e;
    public static final o64 f;
    public static final o64 h;
    public static final o64 n;
    public static final o64 r;
    public static final o64 s;
    public static final o64 w;
    public static final o64 x;
    public static final o64 y;

    static {
        o64 o64Var = new o64("ERROR_CORRECTION", 0);
        a = o64Var;
        o64 o64Var2 = new o64("CHARACTER_SET", 1);
        b = o64Var2;
        o64 o64Var3 = new o64("DATA_MATRIX_SHAPE", 2);
        o64 o64Var4 = new o64("DATA_MATRIX_COMPACT", 3);
        o64 o64Var5 = new o64("MIN_SIZE", 4);
        o64 o64Var6 = new o64("MAX_SIZE", 5);
        o64 o64Var7 = new o64("MARGIN", 6);
        c = o64Var7;
        o64 o64Var8 = new o64("PDF417_COMPACT", 7);
        d = o64Var8;
        o64 o64Var9 = new o64("PDF417_COMPACTION", 8);
        e = o64Var9;
        o64 o64Var10 = new o64("PDF417_DIMENSIONS", 9);
        f = o64Var10;
        o64 o64Var11 = new o64("PDF417_AUTO_ECI", 10);
        h = o64Var11;
        o64 o64Var12 = new o64("AZTEC_LAYERS", 11);
        n = o64Var12;
        o64 o64Var13 = new o64("QR_VERSION", 12);
        r = o64Var13;
        o64 o64Var14 = new o64("QR_MASK_PATTERN", 13);
        s = o64Var14;
        o64 o64Var15 = new o64("QR_COMPACT", 14);
        w = o64Var15;
        o64 o64Var16 = new o64("GS1_FORMAT", 15);
        x = o64Var16;
        o64 o64Var17 = new o64("FORCE_CODE_SET", 16);
        y = o64Var17;
        o64 o64Var18 = new o64("FORCE_C40", 17);
        o64 o64Var19 = new o64("CODE128_COMPACT", 18);
        H = o64Var19;
        I = new o64[]{o64Var, o64Var2, o64Var3, o64Var4, o64Var5, o64Var6, o64Var7, o64Var8, o64Var9, o64Var10, o64Var11, o64Var12, o64Var13, o64Var14, o64Var15, o64Var16, o64Var17, o64Var18, o64Var19};
    }

    public static o64 valueOf(String str) {
        return (o64) Enum.valueOf(o64.class, str);
    }

    public static o64[] values() {
        return (o64[]) I.clone();
    }
}
