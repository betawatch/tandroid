// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u54 {
    public static final u54 E;
    public static final /* synthetic */ u54[] F;
    public static final u54 a;
    public static final u54 b;
    public static final u54 c;
    public static final u54 d;
    public static final u54 e;
    public static final u54 f;
    public static final u54 h;
    public static final u54 n;
    public static final u54 r;
    public static final u54 s;
    public static final u54 w;
    public static final u54 x;
    public static final u54 y;

    static {
        u54 u54Var = new u54("ERROR_CORRECTION", 0);
        a = u54Var;
        u54 u54Var2 = new u54("CHARACTER_SET", 1);
        b = u54Var2;
        u54 u54Var3 = new u54("DATA_MATRIX_SHAPE", 2);
        u54 u54Var4 = new u54("DATA_MATRIX_COMPACT", 3);
        u54 u54Var5 = new u54("MIN_SIZE", 4);
        u54 u54Var6 = new u54("MAX_SIZE", 5);
        u54 u54Var7 = new u54("MARGIN", 6);
        c = u54Var7;
        u54 u54Var8 = new u54("PDF417_COMPACT", 7);
        d = u54Var8;
        u54 u54Var9 = new u54("PDF417_COMPACTION", 8);
        e = u54Var9;
        u54 u54Var10 = new u54("PDF417_DIMENSIONS", 9);
        f = u54Var10;
        u54 u54Var11 = new u54("PDF417_AUTO_ECI", 10);
        h = u54Var11;
        u54 u54Var12 = new u54("AZTEC_LAYERS", 11);
        n = u54Var12;
        u54 u54Var13 = new u54("QR_VERSION", 12);
        r = u54Var13;
        u54 u54Var14 = new u54("QR_MASK_PATTERN", 13);
        s = u54Var14;
        u54 u54Var15 = new u54("QR_COMPACT", 14);
        w = u54Var15;
        u54 u54Var16 = new u54("GS1_FORMAT", 15);
        x = u54Var16;
        u54 u54Var17 = new u54("FORCE_CODE_SET", 16);
        y = u54Var17;
        u54 u54Var18 = new u54("FORCE_C40", 17);
        u54 u54Var19 = new u54("CODE128_COMPACT", 18);
        E = u54Var19;
        F = new u54[]{u54Var, u54Var2, u54Var3, u54Var4, u54Var5, u54Var6, u54Var7, u54Var8, u54Var9, u54Var10, u54Var11, u54Var12, u54Var13, u54Var14, u54Var15, u54Var16, u54Var17, u54Var18, u54Var19};
    }

    public static u54 valueOf(String str) {
        return (u54) Enum.valueOf(u54.class, str);
    }

    public static u54[] values() {
        return (u54[]) F.clone();
    }
}
