// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ri9 {
    public static final ri9 a;
    public static final ri9 b;
    public static final ri9 c;
    public static final ri9 d;
    public static final ri9 e;
    public static final ri9 f;
    public static final /* synthetic */ ri9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    ri9 EF0;

    static {
        ri9 ri9Var = new ri9("OTHER", 0);
        ri9 ri9Var2 = new ri9("ORIENTATION", 1);
        ri9 ri9Var3 = new ri9("BYTE_SEGMENTS", 2);
        a = ri9Var3;
        ri9 ri9Var4 = new ri9("ERROR_CORRECTION_LEVEL", 3);
        b = ri9Var4;
        ri9 ri9Var5 = new ri9("ERRORS_CORRECTED", 4);
        c = ri9Var5;
        ri9 ri9Var6 = new ri9("ERASURES_CORRECTED", 5);
        ri9 ri9Var7 = new ri9("ISSUE_NUMBER", 6);
        ri9 ri9Var8 = new ri9("SUGGESTED_PRICE", 7);
        ri9 ri9Var9 = new ri9("POSSIBLE_COUNTRY", 8);
        ri9 ri9Var10 = new ri9("UPC_EAN_EXTENSION", 9);
        ri9 ri9Var11 = new ri9("PDF417_EXTRA_METADATA", 10);
        ri9 ri9Var12 = new ri9("READER_INIT", 11);
        ri9 ri9Var13 = new ri9("STRUCTURED_APPEND_SEQUENCE", 12);
        d = ri9Var13;
        ri9 ri9Var14 = new ri9("STRUCTURED_APPEND_PARITY", 13);
        e = ri9Var14;
        ri9 ri9Var15 = new ri9("SYMBOLOGY_IDENTIFIER", 14);
        f = ri9Var15;
        h = new ri9[]{ri9Var, ri9Var2, ri9Var3, ri9Var4, ri9Var5, ri9Var6, ri9Var7, ri9Var8, ri9Var9, ri9Var10, ri9Var11, ri9Var12, ri9Var13, ri9Var14, ri9Var15};
    }

    public static ri9 valueOf(String str) {
        return (ri9) Enum.valueOf(ri9.class, str);
    }

    public static ri9[] values() {
        return (ri9[]) h.clone();
    }
}
