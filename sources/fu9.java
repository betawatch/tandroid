// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fu9 {
    public static final fu9 a;
    public static final fu9 b;
    public static final fu9 c;
    public static final fu9 d;
    public static final fu9 e;
    public static final fu9 f;
    public static final /* synthetic */ fu9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    fu9 EF0;

    static {
        fu9 fu9Var = new fu9("OTHER", 0);
        fu9 fu9Var2 = new fu9("ORIENTATION", 1);
        fu9 fu9Var3 = new fu9("BYTE_SEGMENTS", 2);
        a = fu9Var3;
        fu9 fu9Var4 = new fu9("ERROR_CORRECTION_LEVEL", 3);
        b = fu9Var4;
        fu9 fu9Var5 = new fu9("ERRORS_CORRECTED", 4);
        c = fu9Var5;
        fu9 fu9Var6 = new fu9("ERASURES_CORRECTED", 5);
        fu9 fu9Var7 = new fu9("ISSUE_NUMBER", 6);
        fu9 fu9Var8 = new fu9("SUGGESTED_PRICE", 7);
        fu9 fu9Var9 = new fu9("POSSIBLE_COUNTRY", 8);
        fu9 fu9Var10 = new fu9("UPC_EAN_EXTENSION", 9);
        fu9 fu9Var11 = new fu9("PDF417_EXTRA_METADATA", 10);
        fu9 fu9Var12 = new fu9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = fu9Var12;
        fu9 fu9Var13 = new fu9("STRUCTURED_APPEND_PARITY", 12);
        e = fu9Var13;
        fu9 fu9Var14 = new fu9("SYMBOLOGY_IDENTIFIER", 13);
        f = fu9Var14;
        h = new fu9[]{fu9Var, fu9Var2, fu9Var3, fu9Var4, fu9Var5, fu9Var6, fu9Var7, fu9Var8, fu9Var9, fu9Var10, fu9Var11, fu9Var12, fu9Var13, fu9Var14};
    }

    public static fu9 valueOf(String str) {
        return (fu9) Enum.valueOf(fu9.class, str);
    }

    public static fu9[] values() {
        return (fu9[]) h.clone();
    }
}
