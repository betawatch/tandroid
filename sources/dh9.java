// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dh9 {
    public static final dh9 a;
    public static final dh9 b;
    public static final dh9 c;
    public static final dh9 d;
    public static final dh9 e;
    public static final dh9 f;
    public static final /* synthetic */ dh9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    dh9 EF0;

    static {
        dh9 dh9Var = new dh9("OTHER", 0);
        dh9 dh9Var2 = new dh9("ORIENTATION", 1);
        dh9 dh9Var3 = new dh9("BYTE_SEGMENTS", 2);
        a = dh9Var3;
        dh9 dh9Var4 = new dh9("ERROR_CORRECTION_LEVEL", 3);
        b = dh9Var4;
        dh9 dh9Var5 = new dh9("ERRORS_CORRECTED", 4);
        c = dh9Var5;
        dh9 dh9Var6 = new dh9("ERASURES_CORRECTED", 5);
        dh9 dh9Var7 = new dh9("ISSUE_NUMBER", 6);
        dh9 dh9Var8 = new dh9("SUGGESTED_PRICE", 7);
        dh9 dh9Var9 = new dh9("POSSIBLE_COUNTRY", 8);
        dh9 dh9Var10 = new dh9("UPC_EAN_EXTENSION", 9);
        dh9 dh9Var11 = new dh9("PDF417_EXTRA_METADATA", 10);
        dh9 dh9Var12 = new dh9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = dh9Var12;
        dh9 dh9Var13 = new dh9("STRUCTURED_APPEND_PARITY", 12);
        e = dh9Var13;
        dh9 dh9Var14 = new dh9("SYMBOLOGY_IDENTIFIER", 13);
        f = dh9Var14;
        h = new dh9[]{dh9Var, dh9Var2, dh9Var3, dh9Var4, dh9Var5, dh9Var6, dh9Var7, dh9Var8, dh9Var9, dh9Var10, dh9Var11, dh9Var12, dh9Var13, dh9Var14};
    }

    public static dh9 valueOf(String str) {
        return (dh9) Enum.valueOf(dh9.class, str);
    }

    public static dh9[] values() {
        return (dh9[]) h.clone();
    }
}
