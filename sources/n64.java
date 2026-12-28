// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n64 {
    public static final n64 H;
    public static final /* synthetic */ n64[] I;
    public static final n64 a;
    public static final n64 b;
    public static final n64 c;
    public static final n64 d;
    public static final n64 e;
    public static final n64 f;
    public static final n64 h;
    public static final n64 n;
    public static final n64 r;
    public static final n64 s;
    public static final n64 w;
    public static final n64 x;
    public static final n64 y;

    static {
        n64 n64Var = new n64("ERROR_CORRECTION", 0);
        a = n64Var;
        n64 n64Var2 = new n64("CHARACTER_SET", 1);
        b = n64Var2;
        n64 n64Var3 = new n64("DATA_MATRIX_SHAPE", 2);
        n64 n64Var4 = new n64("DATA_MATRIX_COMPACT", 3);
        n64 n64Var5 = new n64("MIN_SIZE", 4);
        n64 n64Var6 = new n64("MAX_SIZE", 5);
        n64 n64Var7 = new n64("MARGIN", 6);
        c = n64Var7;
        n64 n64Var8 = new n64("PDF417_COMPACT", 7);
        d = n64Var8;
        n64 n64Var9 = new n64("PDF417_COMPACTION", 8);
        e = n64Var9;
        n64 n64Var10 = new n64("PDF417_DIMENSIONS", 9);
        f = n64Var10;
        n64 n64Var11 = new n64("PDF417_AUTO_ECI", 10);
        h = n64Var11;
        n64 n64Var12 = new n64("AZTEC_LAYERS", 11);
        n = n64Var12;
        n64 n64Var13 = new n64("QR_VERSION", 12);
        r = n64Var13;
        n64 n64Var14 = new n64("QR_MASK_PATTERN", 13);
        s = n64Var14;
        n64 n64Var15 = new n64("QR_COMPACT", 14);
        w = n64Var15;
        n64 n64Var16 = new n64("GS1_FORMAT", 15);
        x = n64Var16;
        n64 n64Var17 = new n64("FORCE_CODE_SET", 16);
        y = n64Var17;
        n64 n64Var18 = new n64("FORCE_C40", 17);
        n64 n64Var19 = new n64("CODE128_COMPACT", 18);
        H = n64Var19;
        I = new n64[]{n64Var, n64Var2, n64Var3, n64Var4, n64Var5, n64Var6, n64Var7, n64Var8, n64Var9, n64Var10, n64Var11, n64Var12, n64Var13, n64Var14, n64Var15, n64Var16, n64Var17, n64Var18, n64Var19};
    }

    public static n64 valueOf(String str) {
        return (n64) Enum.valueOf(n64.class, str);
    }

    public static n64[] values() {
        return (n64[]) I.clone();
    }
}
