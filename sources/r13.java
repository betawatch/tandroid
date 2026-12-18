// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r13 {
    public static final r13 a;
    public static final /* synthetic */ r13[] b;

    static {
        r13 r13Var = new r13("COROUTINE_SUSPENDED", 0);
        a = r13Var;
        b = new r13[]{r13Var, new r13("UNDECIDED", 1), new r13("RESUMED", 2)};
    }

    public static r13 valueOf(String str) {
        return (r13) Enum.valueOf(r13.class, str);
    }

    public static r13[] values() {
        return (r13[]) b.clone();
    }
}
