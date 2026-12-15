// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bn9 {
    public static final bn9 a;
    public static final bn9 b;
    public static final bn9 c;
    public static final bn9 d;
    public static final bn9 e;
    public static final bn9 f;
    public static final /* synthetic */ bn9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    bn9 EF0;

    static {
        bn9 bn9Var = new bn9("OTHER", 0);
        bn9 bn9Var2 = new bn9("ORIENTATION", 1);
        bn9 bn9Var3 = new bn9("BYTE_SEGMENTS", 2);
        a = bn9Var3;
        bn9 bn9Var4 = new bn9("ERROR_CORRECTION_LEVEL", 3);
        b = bn9Var4;
        bn9 bn9Var5 = new bn9("ERRORS_CORRECTED", 4);
        c = bn9Var5;
        bn9 bn9Var6 = new bn9("ERASURES_CORRECTED", 5);
        bn9 bn9Var7 = new bn9("ISSUE_NUMBER", 6);
        bn9 bn9Var8 = new bn9("SUGGESTED_PRICE", 7);
        bn9 bn9Var9 = new bn9("POSSIBLE_COUNTRY", 8);
        bn9 bn9Var10 = new bn9("UPC_EAN_EXTENSION", 9);
        bn9 bn9Var11 = new bn9("PDF417_EXTRA_METADATA", 10);
        bn9 bn9Var12 = new bn9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = bn9Var12;
        bn9 bn9Var13 = new bn9("STRUCTURED_APPEND_PARITY", 12);
        e = bn9Var13;
        bn9 bn9Var14 = new bn9("SYMBOLOGY_IDENTIFIER", 13);
        f = bn9Var14;
        h = new bn9[]{bn9Var, bn9Var2, bn9Var3, bn9Var4, bn9Var5, bn9Var6, bn9Var7, bn9Var8, bn9Var9, bn9Var10, bn9Var11, bn9Var12, bn9Var13, bn9Var14};
    }

    public static bn9 valueOf(String str) {
        return (bn9) Enum.valueOf(bn9.class, str);
    }

    public static bn9[] values() {
        return (bn9[]) h.clone();
    }
}
