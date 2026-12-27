// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class su9 {
    public static final su9 a;
    public static final su9 b;
    public static final su9 c;
    public static final su9 d;
    public static final su9 e;
    public static final su9 f;
    public static final /* synthetic */ su9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    su9 EF0;

    static {
        su9 su9Var = new su9("OTHER", 0);
        su9 su9Var2 = new su9("ORIENTATION", 1);
        su9 su9Var3 = new su9("BYTE_SEGMENTS", 2);
        a = su9Var3;
        su9 su9Var4 = new su9("ERROR_CORRECTION_LEVEL", 3);
        b = su9Var4;
        su9 su9Var5 = new su9("ERRORS_CORRECTED", 4);
        c = su9Var5;
        su9 su9Var6 = new su9("ERASURES_CORRECTED", 5);
        su9 su9Var7 = new su9("ISSUE_NUMBER", 6);
        su9 su9Var8 = new su9("SUGGESTED_PRICE", 7);
        su9 su9Var9 = new su9("POSSIBLE_COUNTRY", 8);
        su9 su9Var10 = new su9("UPC_EAN_EXTENSION", 9);
        su9 su9Var11 = new su9("PDF417_EXTRA_METADATA", 10);
        su9 su9Var12 = new su9("READER_INIT", 11);
        su9 su9Var13 = new su9("STRUCTURED_APPEND_SEQUENCE", 12);
        d = su9Var13;
        su9 su9Var14 = new su9("STRUCTURED_APPEND_PARITY", 13);
        e = su9Var14;
        su9 su9Var15 = new su9("SYMBOLOGY_IDENTIFIER", 14);
        f = su9Var15;
        h = new su9[]{su9Var, su9Var2, su9Var3, su9Var4, su9Var5, su9Var6, su9Var7, su9Var8, su9Var9, su9Var10, su9Var11, su9Var12, su9Var13, su9Var14, su9Var15};
    }

    public static su9 valueOf(String str) {
        return (su9) Enum.valueOf(su9.class, str);
    }

    public static su9[] values() {
        return (su9[]) h.clone();
    }
}
