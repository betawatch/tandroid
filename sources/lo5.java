// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lo5 {
    public static final lo5 a;
    public static final lo5 b;
    public static final /* synthetic */ lo5[] c;

    static {
        lo5 lo5Var = new lo5("BACK", 0);
        a = lo5Var;
        lo5 lo5Var2 = new lo5("MENU", 1);
        b = lo5Var2;
        c = new lo5[]{lo5Var, lo5Var2};
    }

    public static lo5 valueOf(String str) {
        return (lo5) Enum.valueOf(lo5.class, str);
    }

    public static lo5[] values() {
        return (lo5[]) c.clone();
    }
}
