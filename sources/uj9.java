// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class uj9 {
    public static final uj9 a;
    public static final uj9 b;
    public static final uj9 c;
    public static final uj9 d;
    public static final uj9 e;
    public static final uj9 f;
    public static final /* synthetic */ uj9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    uj9 EF0;

    static {
        uj9 uj9Var = new uj9("OTHER", 0);
        uj9 uj9Var2 = new uj9("ORIENTATION", 1);
        uj9 uj9Var3 = new uj9("BYTE_SEGMENTS", 2);
        a = uj9Var3;
        uj9 uj9Var4 = new uj9("ERROR_CORRECTION_LEVEL", 3);
        b = uj9Var4;
        uj9 uj9Var5 = new uj9("ERRORS_CORRECTED", 4);
        c = uj9Var5;
        uj9 uj9Var6 = new uj9("ERASURES_CORRECTED", 5);
        uj9 uj9Var7 = new uj9("ISSUE_NUMBER", 6);
        uj9 uj9Var8 = new uj9("SUGGESTED_PRICE", 7);
        uj9 uj9Var9 = new uj9("POSSIBLE_COUNTRY", 8);
        uj9 uj9Var10 = new uj9("UPC_EAN_EXTENSION", 9);
        uj9 uj9Var11 = new uj9("PDF417_EXTRA_METADATA", 10);
        uj9 uj9Var12 = new uj9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = uj9Var12;
        uj9 uj9Var13 = new uj9("STRUCTURED_APPEND_PARITY", 12);
        e = uj9Var13;
        uj9 uj9Var14 = new uj9("SYMBOLOGY_IDENTIFIER", 13);
        f = uj9Var14;
        h = new uj9[]{uj9Var, uj9Var2, uj9Var3, uj9Var4, uj9Var5, uj9Var6, uj9Var7, uj9Var8, uj9Var9, uj9Var10, uj9Var11, uj9Var12, uj9Var13, uj9Var14};
    }

    public static uj9 valueOf(String str) {
        return (uj9) Enum.valueOf(uj9.class, str);
    }

    public static uj9[] values() {
        return (uj9[]) h.clone();
    }
}
