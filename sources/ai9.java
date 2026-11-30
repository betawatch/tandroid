// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ai9 {
    public static final ai9 a;
    public static final ai9 b;
    public static final ai9 c;
    public static final ai9 d;
    public static final ai9 e;
    public static final ai9 f;
    public static final /* synthetic */ ai9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    ai9 EF0;

    static {
        ai9 ai9Var = new ai9("OTHER", 0);
        ai9 ai9Var2 = new ai9("ORIENTATION", 1);
        ai9 ai9Var3 = new ai9("BYTE_SEGMENTS", 2);
        a = ai9Var3;
        ai9 ai9Var4 = new ai9("ERROR_CORRECTION_LEVEL", 3);
        b = ai9Var4;
        ai9 ai9Var5 = new ai9("ERRORS_CORRECTED", 4);
        c = ai9Var5;
        ai9 ai9Var6 = new ai9("ERASURES_CORRECTED", 5);
        ai9 ai9Var7 = new ai9("ISSUE_NUMBER", 6);
        ai9 ai9Var8 = new ai9("SUGGESTED_PRICE", 7);
        ai9 ai9Var9 = new ai9("POSSIBLE_COUNTRY", 8);
        ai9 ai9Var10 = new ai9("UPC_EAN_EXTENSION", 9);
        ai9 ai9Var11 = new ai9("PDF417_EXTRA_METADATA", 10);
        ai9 ai9Var12 = new ai9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = ai9Var12;
        ai9 ai9Var13 = new ai9("STRUCTURED_APPEND_PARITY", 12);
        e = ai9Var13;
        ai9 ai9Var14 = new ai9("SYMBOLOGY_IDENTIFIER", 13);
        f = ai9Var14;
        h = new ai9[]{ai9Var, ai9Var2, ai9Var3, ai9Var4, ai9Var5, ai9Var6, ai9Var7, ai9Var8, ai9Var9, ai9Var10, ai9Var11, ai9Var12, ai9Var13, ai9Var14};
    }

    public static ai9 valueOf(String str) {
        return (ai9) Enum.valueOf(ai9.class, str);
    }

    public static ai9[] values() {
        return (ai9[]) h.clone();
    }
}
