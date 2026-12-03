// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tj9 {
    public static final tj9 a;
    public static final tj9 b;
    public static final tj9 c;
    public static final tj9 d;
    public static final tj9 e;
    public static final tj9 f;
    public static final /* synthetic */ tj9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    tj9 EF0;

    static {
        tj9 tj9Var = new tj9("OTHER", 0);
        tj9 tj9Var2 = new tj9("ORIENTATION", 1);
        tj9 tj9Var3 = new tj9("BYTE_SEGMENTS", 2);
        a = tj9Var3;
        tj9 tj9Var4 = new tj9("ERROR_CORRECTION_LEVEL", 3);
        b = tj9Var4;
        tj9 tj9Var5 = new tj9("ERRORS_CORRECTED", 4);
        c = tj9Var5;
        tj9 tj9Var6 = new tj9("ERASURES_CORRECTED", 5);
        tj9 tj9Var7 = new tj9("ISSUE_NUMBER", 6);
        tj9 tj9Var8 = new tj9("SUGGESTED_PRICE", 7);
        tj9 tj9Var9 = new tj9("POSSIBLE_COUNTRY", 8);
        tj9 tj9Var10 = new tj9("UPC_EAN_EXTENSION", 9);
        tj9 tj9Var11 = new tj9("PDF417_EXTRA_METADATA", 10);
        tj9 tj9Var12 = new tj9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = tj9Var12;
        tj9 tj9Var13 = new tj9("STRUCTURED_APPEND_PARITY", 12);
        e = tj9Var13;
        tj9 tj9Var14 = new tj9("SYMBOLOGY_IDENTIFIER", 13);
        f = tj9Var14;
        h = new tj9[]{tj9Var, tj9Var2, tj9Var3, tj9Var4, tj9Var5, tj9Var6, tj9Var7, tj9Var8, tj9Var9, tj9Var10, tj9Var11, tj9Var12, tj9Var13, tj9Var14};
    }

    public static tj9 valueOf(String str) {
        return (tj9) Enum.valueOf(tj9.class, str);
    }

    public static tj9[] values() {
        return (tj9[]) h.clone();
    }
}
