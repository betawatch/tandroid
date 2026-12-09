// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fm9 {
    public static final fm9 a;
    public static final fm9 b;
    public static final fm9 c;
    public static final fm9 d;
    public static final fm9 e;
    public static final fm9 f;
    public static final /* synthetic */ fm9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    fm9 EF0;

    static {
        fm9 fm9Var = new fm9("OTHER", 0);
        fm9 fm9Var2 = new fm9("ORIENTATION", 1);
        fm9 fm9Var3 = new fm9("BYTE_SEGMENTS", 2);
        a = fm9Var3;
        fm9 fm9Var4 = new fm9("ERROR_CORRECTION_LEVEL", 3);
        b = fm9Var4;
        fm9 fm9Var5 = new fm9("ERRORS_CORRECTED", 4);
        c = fm9Var5;
        fm9 fm9Var6 = new fm9("ERASURES_CORRECTED", 5);
        fm9 fm9Var7 = new fm9("ISSUE_NUMBER", 6);
        fm9 fm9Var8 = new fm9("SUGGESTED_PRICE", 7);
        fm9 fm9Var9 = new fm9("POSSIBLE_COUNTRY", 8);
        fm9 fm9Var10 = new fm9("UPC_EAN_EXTENSION", 9);
        fm9 fm9Var11 = new fm9("PDF417_EXTRA_METADATA", 10);
        fm9 fm9Var12 = new fm9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = fm9Var12;
        fm9 fm9Var13 = new fm9("STRUCTURED_APPEND_PARITY", 12);
        e = fm9Var13;
        fm9 fm9Var14 = new fm9("SYMBOLOGY_IDENTIFIER", 13);
        f = fm9Var14;
        h = new fm9[]{fm9Var, fm9Var2, fm9Var3, fm9Var4, fm9Var5, fm9Var6, fm9Var7, fm9Var8, fm9Var9, fm9Var10, fm9Var11, fm9Var12, fm9Var13, fm9Var14};
    }

    public static fm9 valueOf(String str) {
        return (fm9) Enum.valueOf(fm9.class, str);
    }

    public static fm9[] values() {
        return (fm9[]) h.clone();
    }
}
