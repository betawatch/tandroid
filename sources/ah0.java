// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ah0 {
    public static final ah0 a;
    public static final ah0 b;
    public static final ah0 c;
    public static final ah0 d;
    public static final /* synthetic */ ah0[] e;

    static {
        ah0 ah0Var = new ah0("AZTEC", 0);
        a = ah0Var;
        ah0 ah0Var2 = new ah0("CODABAR", 1);
        ah0 ah0Var3 = new ah0("CODE_39", 2);
        ah0 ah0Var4 = new ah0("CODE_93", 3);
        ah0 ah0Var5 = new ah0("CODE_128", 4);
        b = ah0Var5;
        ah0 ah0Var6 = new ah0("DATA_MATRIX", 5);
        ah0 ah0Var7 = new ah0("EAN_8", 6);
        ah0 ah0Var8 = new ah0("EAN_13", 7);
        ah0 ah0Var9 = new ah0("ITF", 8);
        ah0 ah0Var10 = new ah0("MAXICODE", 9);
        ah0 ah0Var11 = new ah0("PDF_417", 10);
        c = ah0Var11;
        ah0 ah0Var12 = new ah0("QR_CODE", 11);
        d = ah0Var12;
        e = new ah0[]{ah0Var, ah0Var2, ah0Var3, ah0Var4, ah0Var5, ah0Var6, ah0Var7, ah0Var8, ah0Var9, ah0Var10, ah0Var11, ah0Var12, new ah0("RSS_14", 12), new ah0("RSS_EXPANDED", 13), new ah0("UPC_A", 14), new ah0("UPC_E", 15), new ah0("UPC_EAN_EXTENSION", 16)};
    }

    public static ah0 valueOf(String str) {
        return (ah0) Enum.valueOf(ah0.class, str);
    }

    public static ah0[] values() {
        return (ah0[]) e.clone();
    }
}
