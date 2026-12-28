// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lm9 {
    public static final lm9 a;
    public static final lm9 b;
    public static final lm9 c;
    public static final lm9 d;
    public static final lm9 e;
    public static final lm9 f;
    public static final /* synthetic */ lm9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    lm9 EF0;

    static {
        lm9 lm9Var = new lm9("OTHER", 0);
        lm9 lm9Var2 = new lm9("ORIENTATION", 1);
        lm9 lm9Var3 = new lm9("BYTE_SEGMENTS", 2);
        a = lm9Var3;
        lm9 lm9Var4 = new lm9("ERROR_CORRECTION_LEVEL", 3);
        b = lm9Var4;
        lm9 lm9Var5 = new lm9("ERRORS_CORRECTED", 4);
        c = lm9Var5;
        lm9 lm9Var6 = new lm9("ERASURES_CORRECTED", 5);
        lm9 lm9Var7 = new lm9("ISSUE_NUMBER", 6);
        lm9 lm9Var8 = new lm9("SUGGESTED_PRICE", 7);
        lm9 lm9Var9 = new lm9("POSSIBLE_COUNTRY", 8);
        lm9 lm9Var10 = new lm9("UPC_EAN_EXTENSION", 9);
        lm9 lm9Var11 = new lm9("PDF417_EXTRA_METADATA", 10);
        lm9 lm9Var12 = new lm9("READER_INIT", 11);
        lm9 lm9Var13 = new lm9("STRUCTURED_APPEND_SEQUENCE", 12);
        d = lm9Var13;
        lm9 lm9Var14 = new lm9("STRUCTURED_APPEND_PARITY", 13);
        e = lm9Var14;
        lm9 lm9Var15 = new lm9("SYMBOLOGY_IDENTIFIER", 14);
        f = lm9Var15;
        h = new lm9[]{lm9Var, lm9Var2, lm9Var3, lm9Var4, lm9Var5, lm9Var6, lm9Var7, lm9Var8, lm9Var9, lm9Var10, lm9Var11, lm9Var12, lm9Var13, lm9Var14, lm9Var15};
    }

    public static lm9 valueOf(String str) {
        return (lm9) Enum.valueOf(lm9.class, str);
    }

    public static lm9[] values() {
        return (lm9[]) h.clone();
    }
}
