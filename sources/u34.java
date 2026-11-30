// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u34 {
    public static final u34 E;
    public static final /* synthetic */ u34[] F;
    public static final u34 a;
    public static final u34 b;
    public static final u34 c;
    public static final u34 d;
    public static final u34 e;
    public static final u34 f;
    public static final u34 h;
    public static final u34 n;
    public static final u34 r;
    public static final u34 s;
    public static final u34 w;
    public static final u34 x;
    public static final u34 y;

    static {
        u34 u34Var = new u34("ERROR_CORRECTION", 0);
        a = u34Var;
        u34 u34Var2 = new u34("CHARACTER_SET", 1);
        b = u34Var2;
        u34 u34Var3 = new u34("DATA_MATRIX_SHAPE", 2);
        u34 u34Var4 = new u34("DATA_MATRIX_COMPACT", 3);
        u34 u34Var5 = new u34("MIN_SIZE", 4);
        u34 u34Var6 = new u34("MAX_SIZE", 5);
        u34 u34Var7 = new u34("MARGIN", 6);
        c = u34Var7;
        u34 u34Var8 = new u34("PDF417_COMPACT", 7);
        d = u34Var8;
        u34 u34Var9 = new u34("PDF417_COMPACTION", 8);
        e = u34Var9;
        u34 u34Var10 = new u34("PDF417_DIMENSIONS", 9);
        f = u34Var10;
        u34 u34Var11 = new u34("PDF417_AUTO_ECI", 10);
        h = u34Var11;
        u34 u34Var12 = new u34("AZTEC_LAYERS", 11);
        n = u34Var12;
        u34 u34Var13 = new u34("QR_VERSION", 12);
        r = u34Var13;
        u34 u34Var14 = new u34("QR_MASK_PATTERN", 13);
        s = u34Var14;
        u34 u34Var15 = new u34("QR_COMPACT", 14);
        w = u34Var15;
        u34 u34Var16 = new u34("GS1_FORMAT", 15);
        x = u34Var16;
        u34 u34Var17 = new u34("FORCE_CODE_SET", 16);
        y = u34Var17;
        u34 u34Var18 = new u34("FORCE_C40", 17);
        u34 u34Var19 = new u34("CODE128_COMPACT", 18);
        E = u34Var19;
        F = new u34[]{u34Var, u34Var2, u34Var3, u34Var4, u34Var5, u34Var6, u34Var7, u34Var8, u34Var9, u34Var10, u34Var11, u34Var12, u34Var13, u34Var14, u34Var15, u34Var16, u34Var17, u34Var18, u34Var19};
    }

    public static u34 valueOf(String str) {
        return (u34) Enum.valueOf(u34.class, str);
    }

    public static u34[] values() {
        return (u34[]) F.clone();
    }
}
