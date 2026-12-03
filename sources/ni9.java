// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ni9 {
    public static final ni9 a;
    public static final ni9 b;
    public static final ni9 c;
    public static final /* synthetic */ ni9[] d;

    static {
        ni9 ni9Var = new ni9("BY_PRICE", 0);
        a = ni9Var;
        ni9 ni9Var2 = new ni9("BY_DATE", 1);
        b = ni9Var2;
        ni9 ni9Var3 = new ni9("BY_NUMBER", 2);
        c = ni9Var3;
        d = new ni9[]{ni9Var, ni9Var2, ni9Var3};
    }

    public static ni9 valueOf(String str) {
        return (ni9) Enum.valueOf(ni9.class, str);
    }

    public static ni9[] values() {
        return (ni9[]) d.clone();
    }
}
