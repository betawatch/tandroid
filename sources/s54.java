// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s54 {
    public static final s54 E;
    public static final /* synthetic */ s54[] F;
    public static final s54 a;
    public static final s54 b;
    public static final s54 c;
    public static final s54 d;
    public static final s54 e;
    public static final s54 f;
    public static final s54 h;
    public static final s54 n;
    public static final s54 r;
    public static final s54 s;
    public static final s54 w;
    public static final s54 x;
    public static final s54 y;

    static {
        s54 s54Var = new s54("ERROR_CORRECTION", 0);
        a = s54Var;
        s54 s54Var2 = new s54("CHARACTER_SET", 1);
        b = s54Var2;
        s54 s54Var3 = new s54("DATA_MATRIX_SHAPE", 2);
        s54 s54Var4 = new s54("DATA_MATRIX_COMPACT", 3);
        s54 s54Var5 = new s54("MIN_SIZE", 4);
        s54 s54Var6 = new s54("MAX_SIZE", 5);
        s54 s54Var7 = new s54("MARGIN", 6);
        c = s54Var7;
        s54 s54Var8 = new s54("PDF417_COMPACT", 7);
        d = s54Var8;
        s54 s54Var9 = new s54("PDF417_COMPACTION", 8);
        e = s54Var9;
        s54 s54Var10 = new s54("PDF417_DIMENSIONS", 9);
        f = s54Var10;
        s54 s54Var11 = new s54("PDF417_AUTO_ECI", 10);
        h = s54Var11;
        s54 s54Var12 = new s54("AZTEC_LAYERS", 11);
        n = s54Var12;
        s54 s54Var13 = new s54("QR_VERSION", 12);
        r = s54Var13;
        s54 s54Var14 = new s54("QR_MASK_PATTERN", 13);
        s = s54Var14;
        s54 s54Var15 = new s54("QR_COMPACT", 14);
        w = s54Var15;
        s54 s54Var16 = new s54("GS1_FORMAT", 15);
        x = s54Var16;
        s54 s54Var17 = new s54("FORCE_CODE_SET", 16);
        y = s54Var17;
        s54 s54Var18 = new s54("FORCE_C40", 17);
        s54 s54Var19 = new s54("CODE128_COMPACT", 18);
        E = s54Var19;
        F = new s54[]{s54Var, s54Var2, s54Var3, s54Var4, s54Var5, s54Var6, s54Var7, s54Var8, s54Var9, s54Var10, s54Var11, s54Var12, s54Var13, s54Var14, s54Var15, s54Var16, s54Var17, s54Var18, s54Var19};
    }

    public static s54 valueOf(String str) {
        return (s54) Enum.valueOf(s54.class, str);
    }

    public static s54[] values() {
        return (s54[]) F.clone();
    }
}
