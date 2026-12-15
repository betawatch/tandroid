// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class en9 {
    public static final en9 a;
    public static final en9 b;
    public static final en9 c;
    public static final en9 d;
    public static final en9 e;
    public static final en9 f;
    public static final /* synthetic */ en9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    en9 EF0;

    static {
        en9 en9Var = new en9("OTHER", 0);
        en9 en9Var2 = new en9("ORIENTATION", 1);
        en9 en9Var3 = new en9("BYTE_SEGMENTS", 2);
        a = en9Var3;
        en9 en9Var4 = new en9("ERROR_CORRECTION_LEVEL", 3);
        b = en9Var4;
        en9 en9Var5 = new en9("ERRORS_CORRECTED", 4);
        c = en9Var5;
        en9 en9Var6 = new en9("ERASURES_CORRECTED", 5);
        en9 en9Var7 = new en9("ISSUE_NUMBER", 6);
        en9 en9Var8 = new en9("SUGGESTED_PRICE", 7);
        en9 en9Var9 = new en9("POSSIBLE_COUNTRY", 8);
        en9 en9Var10 = new en9("UPC_EAN_EXTENSION", 9);
        en9 en9Var11 = new en9("PDF417_EXTRA_METADATA", 10);
        en9 en9Var12 = new en9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = en9Var12;
        en9 en9Var13 = new en9("STRUCTURED_APPEND_PARITY", 12);
        e = en9Var13;
        en9 en9Var14 = new en9("SYMBOLOGY_IDENTIFIER", 13);
        f = en9Var14;
        h = new en9[]{en9Var, en9Var2, en9Var3, en9Var4, en9Var5, en9Var6, en9Var7, en9Var8, en9Var9, en9Var10, en9Var11, en9Var12, en9Var13, en9Var14};
    }

    public static en9 valueOf(String str) {
        return (en9) Enum.valueOf(en9.class, str);
    }

    public static en9[] values() {
        return (en9[]) h.clone();
    }
}
