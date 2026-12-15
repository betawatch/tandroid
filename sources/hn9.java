// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hn9 {
    public static final hn9 a;
    public static final hn9 b;
    public static final hn9 c;
    public static final hn9 d;
    public static final hn9 e;
    public static final hn9 f;
    public static final /* synthetic */ hn9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    hn9 EF0;

    static {
        hn9 hn9Var = new hn9("OTHER", 0);
        hn9 hn9Var2 = new hn9("ORIENTATION", 1);
        hn9 hn9Var3 = new hn9("BYTE_SEGMENTS", 2);
        a = hn9Var3;
        hn9 hn9Var4 = new hn9("ERROR_CORRECTION_LEVEL", 3);
        b = hn9Var4;
        hn9 hn9Var5 = new hn9("ERRORS_CORRECTED", 4);
        c = hn9Var5;
        hn9 hn9Var6 = new hn9("ERASURES_CORRECTED", 5);
        hn9 hn9Var7 = new hn9("ISSUE_NUMBER", 6);
        hn9 hn9Var8 = new hn9("SUGGESTED_PRICE", 7);
        hn9 hn9Var9 = new hn9("POSSIBLE_COUNTRY", 8);
        hn9 hn9Var10 = new hn9("UPC_EAN_EXTENSION", 9);
        hn9 hn9Var11 = new hn9("PDF417_EXTRA_METADATA", 10);
        hn9 hn9Var12 = new hn9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = hn9Var12;
        hn9 hn9Var13 = new hn9("STRUCTURED_APPEND_PARITY", 12);
        e = hn9Var13;
        hn9 hn9Var14 = new hn9("SYMBOLOGY_IDENTIFIER", 13);
        f = hn9Var14;
        h = new hn9[]{hn9Var, hn9Var2, hn9Var3, hn9Var4, hn9Var5, hn9Var6, hn9Var7, hn9Var8, hn9Var9, hn9Var10, hn9Var11, hn9Var12, hn9Var13, hn9Var14};
    }

    public static hn9 valueOf(String str) {
        return (hn9) Enum.valueOf(hn9.class, str);
    }

    public static hn9[] values() {
        return (hn9[]) h.clone();
    }
}
