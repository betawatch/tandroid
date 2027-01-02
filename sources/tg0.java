// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tg0 {
    public static final tg0 a;
    public static final tg0 b;
    public static final tg0 c;
    public static final tg0 d;
    public static final /* synthetic */ tg0[] e;

    static {
        tg0 tg0Var = new tg0("AZTEC", 0);
        a = tg0Var;
        tg0 tg0Var2 = new tg0("CODABAR", 1);
        tg0 tg0Var3 = new tg0("CODE_39", 2);
        tg0 tg0Var4 = new tg0("CODE_93", 3);
        tg0 tg0Var5 = new tg0("CODE_128", 4);
        b = tg0Var5;
        tg0 tg0Var6 = new tg0("DATA_MATRIX", 5);
        tg0 tg0Var7 = new tg0("EAN_8", 6);
        tg0 tg0Var8 = new tg0("EAN_13", 7);
        tg0 tg0Var9 = new tg0("ITF", 8);
        tg0 tg0Var10 = new tg0("MAXICODE", 9);
        tg0 tg0Var11 = new tg0("PDF_417", 10);
        c = tg0Var11;
        tg0 tg0Var12 = new tg0("QR_CODE", 11);
        d = tg0Var12;
        e = new tg0[]{tg0Var, tg0Var2, tg0Var3, tg0Var4, tg0Var5, tg0Var6, tg0Var7, tg0Var8, tg0Var9, tg0Var10, tg0Var11, tg0Var12, new tg0("RSS_14", 12), new tg0("RSS_EXPANDED", 13), new tg0("UPC_A", 14), new tg0("UPC_E", 15), new tg0("UPC_EAN_EXTENSION", 16)};
    }

    public static tg0 valueOf(String str) {
        return (tg0) Enum.valueOf(tg0.class, str);
    }

    public static tg0[] values() {
        return (tg0[]) e.clone();
    }
}
