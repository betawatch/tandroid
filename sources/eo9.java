// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eo9 {
    public static final eo9 a;
    public static final eo9 b;
    public static final eo9 c;
    public static final eo9 d;
    public static final eo9 e;
    public static final eo9 f;
    public static final /* synthetic */ eo9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    eo9 EF0;

    static {
        eo9 eo9Var = new eo9("OTHER", 0);
        eo9 eo9Var2 = new eo9("ORIENTATION", 1);
        eo9 eo9Var3 = new eo9("BYTE_SEGMENTS", 2);
        a = eo9Var3;
        eo9 eo9Var4 = new eo9("ERROR_CORRECTION_LEVEL", 3);
        b = eo9Var4;
        eo9 eo9Var5 = new eo9("ERRORS_CORRECTED", 4);
        c = eo9Var5;
        eo9 eo9Var6 = new eo9("ERASURES_CORRECTED", 5);
        eo9 eo9Var7 = new eo9("ISSUE_NUMBER", 6);
        eo9 eo9Var8 = new eo9("SUGGESTED_PRICE", 7);
        eo9 eo9Var9 = new eo9("POSSIBLE_COUNTRY", 8);
        eo9 eo9Var10 = new eo9("UPC_EAN_EXTENSION", 9);
        eo9 eo9Var11 = new eo9("PDF417_EXTRA_METADATA", 10);
        eo9 eo9Var12 = new eo9("READER_INIT", 11);
        eo9 eo9Var13 = new eo9("STRUCTURED_APPEND_SEQUENCE", 12);
        d = eo9Var13;
        eo9 eo9Var14 = new eo9("STRUCTURED_APPEND_PARITY", 13);
        e = eo9Var14;
        eo9 eo9Var15 = new eo9("SYMBOLOGY_IDENTIFIER", 14);
        f = eo9Var15;
        h = new eo9[]{eo9Var, eo9Var2, eo9Var3, eo9Var4, eo9Var5, eo9Var6, eo9Var7, eo9Var8, eo9Var9, eo9Var10, eo9Var11, eo9Var12, eo9Var13, eo9Var14, eo9Var15};
    }

    public static eo9 valueOf(String str) {
        return (eo9) Enum.valueOf(eo9.class, str);
    }

    public static eo9[] values() {
        return (eo9[]) h.clone();
    }
}
