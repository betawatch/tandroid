// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eg0 {
    public static final eg0 a;
    public static final eg0 b;
    public static final eg0 c;
    public static final eg0 d;
    public static final /* synthetic */ eg0[] e;

    static {
        eg0 eg0Var = new eg0("AZTEC", 0);
        a = eg0Var;
        eg0 eg0Var2 = new eg0("CODABAR", 1);
        eg0 eg0Var3 = new eg0("CODE_39", 2);
        eg0 eg0Var4 = new eg0("CODE_93", 3);
        eg0 eg0Var5 = new eg0("CODE_128", 4);
        b = eg0Var5;
        eg0 eg0Var6 = new eg0("DATA_MATRIX", 5);
        eg0 eg0Var7 = new eg0("EAN_8", 6);
        eg0 eg0Var8 = new eg0("EAN_13", 7);
        eg0 eg0Var9 = new eg0("ITF", 8);
        eg0 eg0Var10 = new eg0("MAXICODE", 9);
        eg0 eg0Var11 = new eg0("PDF_417", 10);
        c = eg0Var11;
        eg0 eg0Var12 = new eg0("QR_CODE", 11);
        d = eg0Var12;
        e = new eg0[]{eg0Var, eg0Var2, eg0Var3, eg0Var4, eg0Var5, eg0Var6, eg0Var7, eg0Var8, eg0Var9, eg0Var10, eg0Var11, eg0Var12, new eg0("RSS_14", 12), new eg0("RSS_EXPANDED", 13), new eg0("UPC_A", 14), new eg0("UPC_E", 15), new eg0("UPC_EAN_EXTENSION", 16)};
    }

    public static eg0 valueOf(String str) {
        return (eg0) Enum.valueOf(eg0.class, str);
    }

    public static eg0[] values() {
        return (eg0[]) e.clone();
    }
}
