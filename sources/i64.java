// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i64 {
    public static final i64 E;
    public static final /* synthetic */ i64[] F;
    public static final i64 a;
    public static final i64 b;
    public static final i64 c;
    public static final i64 d;
    public static final i64 e;
    public static final i64 f;
    public static final i64 h;
    public static final i64 n;
    public static final i64 r;
    public static final i64 s;
    public static final i64 w;
    public static final i64 x;
    public static final i64 y;

    static {
        i64 i64Var = new i64("ERROR_CORRECTION", 0);
        a = i64Var;
        i64 i64Var2 = new i64("CHARACTER_SET", 1);
        b = i64Var2;
        i64 i64Var3 = new i64("DATA_MATRIX_SHAPE", 2);
        i64 i64Var4 = new i64("DATA_MATRIX_COMPACT", 3);
        i64 i64Var5 = new i64("MIN_SIZE", 4);
        i64 i64Var6 = new i64("MAX_SIZE", 5);
        i64 i64Var7 = new i64("MARGIN", 6);
        c = i64Var7;
        i64 i64Var8 = new i64("PDF417_COMPACT", 7);
        d = i64Var8;
        i64 i64Var9 = new i64("PDF417_COMPACTION", 8);
        e = i64Var9;
        i64 i64Var10 = new i64("PDF417_DIMENSIONS", 9);
        f = i64Var10;
        i64 i64Var11 = new i64("PDF417_AUTO_ECI", 10);
        h = i64Var11;
        i64 i64Var12 = new i64("AZTEC_LAYERS", 11);
        n = i64Var12;
        i64 i64Var13 = new i64("QR_VERSION", 12);
        r = i64Var13;
        i64 i64Var14 = new i64("QR_MASK_PATTERN", 13);
        s = i64Var14;
        i64 i64Var15 = new i64("QR_COMPACT", 14);
        w = i64Var15;
        i64 i64Var16 = new i64("GS1_FORMAT", 15);
        x = i64Var16;
        i64 i64Var17 = new i64("FORCE_CODE_SET", 16);
        y = i64Var17;
        i64 i64Var18 = new i64("FORCE_C40", 17);
        i64 i64Var19 = new i64("CODE128_COMPACT", 18);
        E = i64Var19;
        F = new i64[]{i64Var, i64Var2, i64Var3, i64Var4, i64Var5, i64Var6, i64Var7, i64Var8, i64Var9, i64Var10, i64Var11, i64Var12, i64Var13, i64Var14, i64Var15, i64Var16, i64Var17, i64Var18, i64Var19};
    }

    public static i64 valueOf(String str) {
        return (i64) Enum.valueOf(i64.class, str);
    }

    public static i64[] values() {
        return (i64[]) F.clone();
    }
}
