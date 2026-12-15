// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fn9 {
    public static final fn9 a;
    public static final fn9 b;
    public static final fn9 c;
    public static final fn9 d;
    public static final fn9 e;
    public static final fn9 f;
    public static final /* synthetic */ fn9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    fn9 EF0;

    static {
        fn9 fn9Var = new fn9("OTHER", 0);
        fn9 fn9Var2 = new fn9("ORIENTATION", 1);
        fn9 fn9Var3 = new fn9("BYTE_SEGMENTS", 2);
        a = fn9Var3;
        fn9 fn9Var4 = new fn9("ERROR_CORRECTION_LEVEL", 3);
        b = fn9Var4;
        fn9 fn9Var5 = new fn9("ERRORS_CORRECTED", 4);
        c = fn9Var5;
        fn9 fn9Var6 = new fn9("ERASURES_CORRECTED", 5);
        fn9 fn9Var7 = new fn9("ISSUE_NUMBER", 6);
        fn9 fn9Var8 = new fn9("SUGGESTED_PRICE", 7);
        fn9 fn9Var9 = new fn9("POSSIBLE_COUNTRY", 8);
        fn9 fn9Var10 = new fn9("UPC_EAN_EXTENSION", 9);
        fn9 fn9Var11 = new fn9("PDF417_EXTRA_METADATA", 10);
        fn9 fn9Var12 = new fn9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = fn9Var12;
        fn9 fn9Var13 = new fn9("STRUCTURED_APPEND_PARITY", 12);
        e = fn9Var13;
        fn9 fn9Var14 = new fn9("SYMBOLOGY_IDENTIFIER", 13);
        f = fn9Var14;
        h = new fn9[]{fn9Var, fn9Var2, fn9Var3, fn9Var4, fn9Var5, fn9Var6, fn9Var7, fn9Var8, fn9Var9, fn9Var10, fn9Var11, fn9Var12, fn9Var13, fn9Var14};
    }

    public static fn9 valueOf(String str) {
        return (fn9) Enum.valueOf(fn9.class, str);
    }

    public static fn9[] values() {
        return (fn9[]) h.clone();
    }
}
