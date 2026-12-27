// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rv9 {
    public static final rv9 a;
    public static final rv9 b;
    public static final rv9 c;
    public static final rv9 d;
    public static final rv9 e;
    public static final rv9 f;
    public static final /* synthetic */ rv9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    rv9 EF0;

    static {
        rv9 rv9Var = new rv9("OTHER", 0);
        rv9 rv9Var2 = new rv9("ORIENTATION", 1);
        rv9 rv9Var3 = new rv9("BYTE_SEGMENTS", 2);
        a = rv9Var3;
        rv9 rv9Var4 = new rv9("ERROR_CORRECTION_LEVEL", 3);
        b = rv9Var4;
        rv9 rv9Var5 = new rv9("ERRORS_CORRECTED", 4);
        c = rv9Var5;
        rv9 rv9Var6 = new rv9("ERASURES_CORRECTED", 5);
        rv9 rv9Var7 = new rv9("ISSUE_NUMBER", 6);
        rv9 rv9Var8 = new rv9("SUGGESTED_PRICE", 7);
        rv9 rv9Var9 = new rv9("POSSIBLE_COUNTRY", 8);
        rv9 rv9Var10 = new rv9("UPC_EAN_EXTENSION", 9);
        rv9 rv9Var11 = new rv9("PDF417_EXTRA_METADATA", 10);
        rv9 rv9Var12 = new rv9("READER_INIT", 11);
        rv9 rv9Var13 = new rv9("STRUCTURED_APPEND_SEQUENCE", 12);
        d = rv9Var13;
        rv9 rv9Var14 = new rv9("STRUCTURED_APPEND_PARITY", 13);
        e = rv9Var14;
        rv9 rv9Var15 = new rv9("SYMBOLOGY_IDENTIFIER", 14);
        f = rv9Var15;
        h = new rv9[]{rv9Var, rv9Var2, rv9Var3, rv9Var4, rv9Var5, rv9Var6, rv9Var7, rv9Var8, rv9Var9, rv9Var10, rv9Var11, rv9Var12, rv9Var13, rv9Var14, rv9Var15};
    }

    public static rv9 valueOf(String str) {
        return (rv9) Enum.valueOf(rv9.class, str);
    }

    public static rv9[] values() {
        return (rv9[]) h.clone();
    }
}
