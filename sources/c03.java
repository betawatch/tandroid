// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c03 {
    public static final c03 a;
    public static final /* synthetic */ c03[] b;

    static {
        c03 c03Var = new c03("COROUTINE_SUSPENDED", 0);
        a = c03Var;
        b = new c03[]{c03Var, new c03("UNDECIDED", 1), new c03("RESUMED", 2)};
    }

    public static c03 valueOf(String str) {
        return (c03) Enum.valueOf(c03.class, str);
    }

    public static c03[] values() {
        return (c03[]) b.clone();
    }
}
