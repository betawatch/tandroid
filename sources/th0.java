// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class th0 {
    public static final th0 a;
    public static final th0 b;
    public static final th0 c;
    public static final th0 d;
    public static final /* synthetic */ th0[] e;

    static {
        th0 th0Var = new th0("AZTEC", 0);
        a = th0Var;
        th0 th0Var2 = new th0("CODABAR", 1);
        th0 th0Var3 = new th0("CODE_39", 2);
        th0 th0Var4 = new th0("CODE_93", 3);
        th0 th0Var5 = new th0("CODE_128", 4);
        b = th0Var5;
        th0 th0Var6 = new th0("DATA_MATRIX", 5);
        th0 th0Var7 = new th0("EAN_8", 6);
        th0 th0Var8 = new th0("EAN_13", 7);
        th0 th0Var9 = new th0("ITF", 8);
        th0 th0Var10 = new th0("MAXICODE", 9);
        th0 th0Var11 = new th0("PDF_417", 10);
        c = th0Var11;
        th0 th0Var12 = new th0("QR_CODE", 11);
        d = th0Var12;
        e = new th0[]{th0Var, th0Var2, th0Var3, th0Var4, th0Var5, th0Var6, th0Var7, th0Var8, th0Var9, th0Var10, th0Var11, th0Var12, new th0("RSS_14", 12), new th0("RSS_EXPANDED", 13), new th0("UPC_A", 14), new th0("UPC_E", 15), new th0("UPC_EAN_EXTENSION", 16)};
    }

    public static th0 valueOf(String str) {
        return (th0) Enum.valueOf(th0.class, str);
    }

    public static th0[] values() {
        return (th0[]) e.clone();
    }
}
