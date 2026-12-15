// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kg0 {
    public static final kg0 a;
    public static final kg0 b;
    public static final kg0 c;
    public static final kg0 d;
    public static final /* synthetic */ kg0[] e;

    static {
        kg0 kg0Var = new kg0("AZTEC", 0);
        a = kg0Var;
        kg0 kg0Var2 = new kg0("CODABAR", 1);
        kg0 kg0Var3 = new kg0("CODE_39", 2);
        kg0 kg0Var4 = new kg0("CODE_93", 3);
        kg0 kg0Var5 = new kg0("CODE_128", 4);
        b = kg0Var5;
        kg0 kg0Var6 = new kg0("DATA_MATRIX", 5);
        kg0 kg0Var7 = new kg0("EAN_8", 6);
        kg0 kg0Var8 = new kg0("EAN_13", 7);
        kg0 kg0Var9 = new kg0("ITF", 8);
        kg0 kg0Var10 = new kg0("MAXICODE", 9);
        kg0 kg0Var11 = new kg0("PDF_417", 10);
        c = kg0Var11;
        kg0 kg0Var12 = new kg0("QR_CODE", 11);
        d = kg0Var12;
        e = new kg0[]{kg0Var, kg0Var2, kg0Var3, kg0Var4, kg0Var5, kg0Var6, kg0Var7, kg0Var8, kg0Var9, kg0Var10, kg0Var11, kg0Var12, new kg0("RSS_14", 12), new kg0("RSS_EXPANDED", 13), new kg0("UPC_A", 14), new kg0("UPC_E", 15), new kg0("UPC_EAN_EXTENSION", 16)};
    }

    public static kg0 valueOf(String str) {
        return (kg0) Enum.valueOf(kg0.class, str);
    }

    public static kg0[] values() {
        return (kg0[]) e.clone();
    }
}
