// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sz2 {
    public static final sz2 a;
    public static final /* synthetic */ sz2[] b;

    static {
        sz2 sz2Var = new sz2("COROUTINE_SUSPENDED", 0);
        a = sz2Var;
        b = new sz2[]{sz2Var, new sz2("UNDECIDED", 1), new sz2("RESUMED", 2)};
    }

    public static sz2 valueOf(String str) {
        return (sz2) Enum.valueOf(sz2.class, str);
    }

    public static sz2[] values() {
        return (sz2[]) b.clone();
    }
}
