// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class al9 {
    public static final al9 a;
    public static final al9 b;
    public static final al9 c;
    public static final al9 d;
    public static final al9 e;
    public static final al9 f;
    public static final /* synthetic */ al9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    al9 EF0;

    static {
        al9 al9Var = new al9("OTHER", 0);
        al9 al9Var2 = new al9("ORIENTATION", 1);
        al9 al9Var3 = new al9("BYTE_SEGMENTS", 2);
        a = al9Var3;
        al9 al9Var4 = new al9("ERROR_CORRECTION_LEVEL", 3);
        b = al9Var4;
        al9 al9Var5 = new al9("ERRORS_CORRECTED", 4);
        c = al9Var5;
        al9 al9Var6 = new al9("ERASURES_CORRECTED", 5);
        al9 al9Var7 = new al9("ISSUE_NUMBER", 6);
        al9 al9Var8 = new al9("SUGGESTED_PRICE", 7);
        al9 al9Var9 = new al9("POSSIBLE_COUNTRY", 8);
        al9 al9Var10 = new al9("UPC_EAN_EXTENSION", 9);
        al9 al9Var11 = new al9("PDF417_EXTRA_METADATA", 10);
        al9 al9Var12 = new al9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = al9Var12;
        al9 al9Var13 = new al9("STRUCTURED_APPEND_PARITY", 12);
        e = al9Var13;
        al9 al9Var14 = new al9("SYMBOLOGY_IDENTIFIER", 13);
        f = al9Var14;
        h = new al9[]{al9Var, al9Var2, al9Var3, al9Var4, al9Var5, al9Var6, al9Var7, al9Var8, al9Var9, al9Var10, al9Var11, al9Var12, al9Var13, al9Var14};
    }

    public static al9 valueOf(String str) {
        return (al9) Enum.valueOf(al9.class, str);
    }

    public static al9[] values() {
        return (al9[]) h.clone();
    }
}
