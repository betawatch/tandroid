// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class lf0 {
    public static final lf0 a;
    public static final lf0 b;
    public static final lf0 c;
    public static final lf0 d;
    public static final /* synthetic */ lf0[] e;

    static {
        lf0 lf0Var = new lf0("AZTEC", 0);
        a = lf0Var;
        lf0 lf0Var2 = new lf0("CODABAR", 1);
        lf0 lf0Var3 = new lf0("CODE_39", 2);
        lf0 lf0Var4 = new lf0("CODE_93", 3);
        lf0 lf0Var5 = new lf0("CODE_128", 4);
        b = lf0Var5;
        lf0 lf0Var6 = new lf0("DATA_MATRIX", 5);
        lf0 lf0Var7 = new lf0("EAN_8", 6);
        lf0 lf0Var8 = new lf0("EAN_13", 7);
        lf0 lf0Var9 = new lf0("ITF", 8);
        lf0 lf0Var10 = new lf0("MAXICODE", 9);
        lf0 lf0Var11 = new lf0("PDF_417", 10);
        c = lf0Var11;
        lf0 lf0Var12 = new lf0("QR_CODE", 11);
        d = lf0Var12;
        e = new lf0[]{lf0Var, lf0Var2, lf0Var3, lf0Var4, lf0Var5, lf0Var6, lf0Var7, lf0Var8, lf0Var9, lf0Var10, lf0Var11, lf0Var12, new lf0("RSS_14", 12), new lf0("RSS_EXPANDED", 13), new lf0("UPC_A", 14), new lf0("UPC_E", 15), new lf0("UPC_EAN_EXTENSION", 16)};
    }

    public static lf0 valueOf(String str) {
        return (lf0) Enum.valueOf(lf0.class, str);
    }

    public static lf0[] values() {
        return (lf0[]) e.clone();
    }
}
