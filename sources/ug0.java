// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ug0 {
    public static final ug0 a;
    public static final ug0 b;
    public static final ug0 c;
    public static final ug0 d;
    public static final /* synthetic */ ug0[] e;

    static {
        ug0 ug0Var = new ug0("AZTEC", 0);
        a = ug0Var;
        ug0 ug0Var2 = new ug0("CODABAR", 1);
        ug0 ug0Var3 = new ug0("CODE_39", 2);
        ug0 ug0Var4 = new ug0("CODE_93", 3);
        ug0 ug0Var5 = new ug0("CODE_128", 4);
        b = ug0Var5;
        ug0 ug0Var6 = new ug0("DATA_MATRIX", 5);
        ug0 ug0Var7 = new ug0("EAN_8", 6);
        ug0 ug0Var8 = new ug0("EAN_13", 7);
        ug0 ug0Var9 = new ug0("ITF", 8);
        ug0 ug0Var10 = new ug0("MAXICODE", 9);
        ug0 ug0Var11 = new ug0("PDF_417", 10);
        c = ug0Var11;
        ug0 ug0Var12 = new ug0("QR_CODE", 11);
        d = ug0Var12;
        e = new ug0[]{ug0Var, ug0Var2, ug0Var3, ug0Var4, ug0Var5, ug0Var6, ug0Var7, ug0Var8, ug0Var9, ug0Var10, ug0Var11, ug0Var12, new ug0("RSS_14", 12), new ug0("RSS_EXPANDED", 13), new ug0("UPC_A", 14), new ug0("UPC_E", 15), new ug0("UPC_EAN_EXTENSION", 16)};
    }

    public static ug0 valueOf(String str) {
        return (ug0) Enum.valueOf(ug0.class, str);
    }

    public static ug0[] values() {
        return (ug0[]) e.clone();
    }
}
