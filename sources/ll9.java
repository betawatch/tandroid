// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ll9 {
    public static final ll9 a;
    public static final ll9 b;
    public static final ll9 c;
    public static final ll9 d;
    public static final ll9 e;
    public static final ll9 f;
    public static final /* synthetic */ ll9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    ll9 EF0;

    static {
        ll9 ll9Var = new ll9("OTHER", 0);
        ll9 ll9Var2 = new ll9("ORIENTATION", 1);
        ll9 ll9Var3 = new ll9("BYTE_SEGMENTS", 2);
        a = ll9Var3;
        ll9 ll9Var4 = new ll9("ERROR_CORRECTION_LEVEL", 3);
        b = ll9Var4;
        ll9 ll9Var5 = new ll9("ERRORS_CORRECTED", 4);
        c = ll9Var5;
        ll9 ll9Var6 = new ll9("ERASURES_CORRECTED", 5);
        ll9 ll9Var7 = new ll9("ISSUE_NUMBER", 6);
        ll9 ll9Var8 = new ll9("SUGGESTED_PRICE", 7);
        ll9 ll9Var9 = new ll9("POSSIBLE_COUNTRY", 8);
        ll9 ll9Var10 = new ll9("UPC_EAN_EXTENSION", 9);
        ll9 ll9Var11 = new ll9("PDF417_EXTRA_METADATA", 10);
        ll9 ll9Var12 = new ll9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = ll9Var12;
        ll9 ll9Var13 = new ll9("STRUCTURED_APPEND_PARITY", 12);
        e = ll9Var13;
        ll9 ll9Var14 = new ll9("SYMBOLOGY_IDENTIFIER", 13);
        f = ll9Var14;
        h = new ll9[]{ll9Var, ll9Var2, ll9Var3, ll9Var4, ll9Var5, ll9Var6, ll9Var7, ll9Var8, ll9Var9, ll9Var10, ll9Var11, ll9Var12, ll9Var13, ll9Var14};
    }

    public static ll9 valueOf(String str) {
        return (ll9) Enum.valueOf(ll9.class, str);
    }

    public static ll9[] values() {
        return (ll9[]) h.clone();
    }
}
