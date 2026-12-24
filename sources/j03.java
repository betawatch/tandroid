// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class j03 {
    public static final j03 a;
    public static final /* synthetic */ j03[] b;

    static {
        j03 j03Var = new j03("COROUTINE_SUSPENDED", 0);
        a = j03Var;
        b = new j03[]{j03Var, new j03("UNDECIDED", 1), new j03("RESUMED", 2)};
    }

    public static j03 valueOf(String str) {
        return (j03) Enum.valueOf(j03.class, str);
    }

    public static j03[] values() {
        return (j03[]) b.clone();
    }
}
