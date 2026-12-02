// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ej9 {
    public static final ej9 a;
    public static final ej9 b;
    public static final ej9 c;
    public static final ej9 d;
    public static final ej9 e;
    public static final ej9 f;
    public static final /* synthetic */ ej9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    ej9 EF0;

    static {
        ej9 ej9Var = new ej9("OTHER", 0);
        ej9 ej9Var2 = new ej9("ORIENTATION", 1);
        ej9 ej9Var3 = new ej9("BYTE_SEGMENTS", 2);
        a = ej9Var3;
        ej9 ej9Var4 = new ej9("ERROR_CORRECTION_LEVEL", 3);
        b = ej9Var4;
        ej9 ej9Var5 = new ej9("ERRORS_CORRECTED", 4);
        c = ej9Var5;
        ej9 ej9Var6 = new ej9("ERASURES_CORRECTED", 5);
        ej9 ej9Var7 = new ej9("ISSUE_NUMBER", 6);
        ej9 ej9Var8 = new ej9("SUGGESTED_PRICE", 7);
        ej9 ej9Var9 = new ej9("POSSIBLE_COUNTRY", 8);
        ej9 ej9Var10 = new ej9("UPC_EAN_EXTENSION", 9);
        ej9 ej9Var11 = new ej9("PDF417_EXTRA_METADATA", 10);
        ej9 ej9Var12 = new ej9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = ej9Var12;
        ej9 ej9Var13 = new ej9("STRUCTURED_APPEND_PARITY", 12);
        e = ej9Var13;
        ej9 ej9Var14 = new ej9("SYMBOLOGY_IDENTIFIER", 13);
        f = ej9Var14;
        h = new ej9[]{ej9Var, ej9Var2, ej9Var3, ej9Var4, ej9Var5, ej9Var6, ej9Var7, ej9Var8, ej9Var9, ej9Var10, ej9Var11, ej9Var12, ej9Var13, ej9Var14};
    }

    public static ej9 valueOf(String str) {
        return (ej9) Enum.valueOf(ej9.class, str);
    }

    public static ej9[] values() {
        return (ej9[]) h.clone();
    }
}
