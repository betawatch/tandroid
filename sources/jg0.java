// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jg0 {
    public static final jg0 a;
    public static final jg0 b;
    public static final jg0 c;
    public static final jg0 d;
    public static final /* synthetic */ jg0[] e;

    static {
        jg0 jg0Var = new jg0("AZTEC", 0);
        a = jg0Var;
        jg0 jg0Var2 = new jg0("CODABAR", 1);
        jg0 jg0Var3 = new jg0("CODE_39", 2);
        jg0 jg0Var4 = new jg0("CODE_93", 3);
        jg0 jg0Var5 = new jg0("CODE_128", 4);
        b = jg0Var5;
        jg0 jg0Var6 = new jg0("DATA_MATRIX", 5);
        jg0 jg0Var7 = new jg0("EAN_8", 6);
        jg0 jg0Var8 = new jg0("EAN_13", 7);
        jg0 jg0Var9 = new jg0("ITF", 8);
        jg0 jg0Var10 = new jg0("MAXICODE", 9);
        jg0 jg0Var11 = new jg0("PDF_417", 10);
        c = jg0Var11;
        jg0 jg0Var12 = new jg0("QR_CODE", 11);
        d = jg0Var12;
        e = new jg0[]{jg0Var, jg0Var2, jg0Var3, jg0Var4, jg0Var5, jg0Var6, jg0Var7, jg0Var8, jg0Var9, jg0Var10, jg0Var11, jg0Var12, new jg0("RSS_14", 12), new jg0("RSS_EXPANDED", 13), new jg0("UPC_A", 14), new jg0("UPC_E", 15), new jg0("UPC_EAN_EXTENSION", 16)};
    }

    public static jg0 valueOf(String str) {
        return (jg0) Enum.valueOf(jg0.class, str);
    }

    public static jg0[] values() {
        return (jg0[]) e.clone();
    }
}
