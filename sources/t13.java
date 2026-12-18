// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t13 {
    public static final t13 a;
    public static final t13 b;
    public static final /* synthetic */ t13[] c;

    static {
        t13 t13Var = new t13("DEFAULT", 0);
        a = t13Var;
        t13 t13Var2 = new t13("LAZY", 1);
        t13 t13Var3 = new t13("ATOMIC", 2);
        b = t13Var3;
        c = new t13[]{t13Var, t13Var2, t13Var3, new t13("UNDISPATCHED", 3)};
    }

    public static t13 valueOf(String str) {
        return (t13) Enum.valueOf(t13.class, str);
    }

    public static t13[] values() {
        return (t13[]) c.clone();
    }
}
