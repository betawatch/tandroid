// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l23 {
    public static final l23 a;
    public static final /* synthetic */ l23[] b;

    static {
        l23 l23Var = new l23("COROUTINE_SUSPENDED", 0);
        a = l23Var;
        b = new l23[]{l23Var, new l23("UNDECIDED", 1), new l23("RESUMED", 2)};
    }

    public static l23 valueOf(String str) {
        return (l23) Enum.valueOf(l23.class, str);
    }

    public static l23[] values() {
        return (l23[]) b.clone();
    }
}
