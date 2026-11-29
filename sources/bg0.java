// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bg0 {
    public static final bg0 a;
    public static final bg0 b;
    public static final bg0 c;
    public static final bg0 d;
    public static final /* synthetic */ bg0[] e;

    static {
        bg0 bg0Var = new bg0("AZTEC", 0);
        a = bg0Var;
        bg0 bg0Var2 = new bg0("CODABAR", 1);
        bg0 bg0Var3 = new bg0("CODE_39", 2);
        bg0 bg0Var4 = new bg0("CODE_93", 3);
        bg0 bg0Var5 = new bg0("CODE_128", 4);
        b = bg0Var5;
        bg0 bg0Var6 = new bg0("DATA_MATRIX", 5);
        bg0 bg0Var7 = new bg0("EAN_8", 6);
        bg0 bg0Var8 = new bg0("EAN_13", 7);
        bg0 bg0Var9 = new bg0("ITF", 8);
        bg0 bg0Var10 = new bg0("MAXICODE", 9);
        bg0 bg0Var11 = new bg0("PDF_417", 10);
        c = bg0Var11;
        bg0 bg0Var12 = new bg0("QR_CODE", 11);
        d = bg0Var12;
        e = new bg0[]{bg0Var, bg0Var2, bg0Var3, bg0Var4, bg0Var5, bg0Var6, bg0Var7, bg0Var8, bg0Var9, bg0Var10, bg0Var11, bg0Var12, new bg0("RSS_14", 12), new bg0("RSS_EXPANDED", 13), new bg0("UPC_A", 14), new bg0("UPC_E", 15), new bg0("UPC_EAN_EXTENSION", 16)};
    }

    public static bg0 valueOf(String str) {
        return (bg0) Enum.valueOf(bg0.class, str);
    }

    public static bg0[] values() {
        return (bg0[]) e.clone();
    }
}
