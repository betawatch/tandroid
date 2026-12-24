// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dp9 {
    public static final dp9 a;
    public static final dp9 b;
    public static final dp9 c;
    public static final dp9 d;
    public static final dp9 e;
    public static final dp9 f;
    public static final /* synthetic */ dp9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    dp9 EF0;

    static {
        dp9 dp9Var = new dp9("OTHER", 0);
        dp9 dp9Var2 = new dp9("ORIENTATION", 1);
        dp9 dp9Var3 = new dp9("BYTE_SEGMENTS", 2);
        a = dp9Var3;
        dp9 dp9Var4 = new dp9("ERROR_CORRECTION_LEVEL", 3);
        b = dp9Var4;
        dp9 dp9Var5 = new dp9("ERRORS_CORRECTED", 4);
        c = dp9Var5;
        dp9 dp9Var6 = new dp9("ERASURES_CORRECTED", 5);
        dp9 dp9Var7 = new dp9("ISSUE_NUMBER", 6);
        dp9 dp9Var8 = new dp9("SUGGESTED_PRICE", 7);
        dp9 dp9Var9 = new dp9("POSSIBLE_COUNTRY", 8);
        dp9 dp9Var10 = new dp9("UPC_EAN_EXTENSION", 9);
        dp9 dp9Var11 = new dp9("PDF417_EXTRA_METADATA", 10);
        dp9 dp9Var12 = new dp9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = dp9Var12;
        dp9 dp9Var13 = new dp9("STRUCTURED_APPEND_PARITY", 12);
        e = dp9Var13;
        dp9 dp9Var14 = new dp9("SYMBOLOGY_IDENTIFIER", 13);
        f = dp9Var14;
        h = new dp9[]{dp9Var, dp9Var2, dp9Var3, dp9Var4, dp9Var5, dp9Var6, dp9Var7, dp9Var8, dp9Var9, dp9Var10, dp9Var11, dp9Var12, dp9Var13, dp9Var14};
    }

    public static dp9 valueOf(String str) {
        return (dp9) Enum.valueOf(dp9.class, str);
    }

    public static dp9[] values() {
        return (dp9[]) h.clone();
    }
}
