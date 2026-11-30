// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tg9 {
    public static final tg9 a;
    public static final tg9 b;
    public static final tg9 c;
    public static final tg9 d;
    public static final tg9 e;
    public static final tg9 f;
    public static final /* synthetic */ tg9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    tg9 EF0;

    static {
        tg9 tg9Var = new tg9("OTHER", 0);
        tg9 tg9Var2 = new tg9("ORIENTATION", 1);
        tg9 tg9Var3 = new tg9("BYTE_SEGMENTS", 2);
        a = tg9Var3;
        tg9 tg9Var4 = new tg9("ERROR_CORRECTION_LEVEL", 3);
        b = tg9Var4;
        tg9 tg9Var5 = new tg9("ERRORS_CORRECTED", 4);
        c = tg9Var5;
        tg9 tg9Var6 = new tg9("ERASURES_CORRECTED", 5);
        tg9 tg9Var7 = new tg9("ISSUE_NUMBER", 6);
        tg9 tg9Var8 = new tg9("SUGGESTED_PRICE", 7);
        tg9 tg9Var9 = new tg9("POSSIBLE_COUNTRY", 8);
        tg9 tg9Var10 = new tg9("UPC_EAN_EXTENSION", 9);
        tg9 tg9Var11 = new tg9("PDF417_EXTRA_METADATA", 10);
        tg9 tg9Var12 = new tg9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = tg9Var12;
        tg9 tg9Var13 = new tg9("STRUCTURED_APPEND_PARITY", 12);
        e = tg9Var13;
        tg9 tg9Var14 = new tg9("SYMBOLOGY_IDENTIFIER", 13);
        f = tg9Var14;
        h = new tg9[]{tg9Var, tg9Var2, tg9Var3, tg9Var4, tg9Var5, tg9Var6, tg9Var7, tg9Var8, tg9Var9, tg9Var10, tg9Var11, tg9Var12, tg9Var13, tg9Var14};
    }

    public static tg9 valueOf(String str) {
        return (tg9) Enum.valueOf(tg9.class, str);
    }

    public static tg9[] values() {
        return (tg9[]) h.clone();
    }
}
