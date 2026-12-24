// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t23 {
    public static final t23 a;
    public static final /* synthetic */ t23[] b;

    static {
        t23 t23Var = new t23("COROUTINE_SUSPENDED", 0);
        a = t23Var;
        b = new t23[]{t23Var, new t23("UNDECIDED", 1), new t23("RESUMED", 2)};
    }

    public static t23 valueOf(String str) {
        return (t23) Enum.valueOf(t23.class, str);
    }

    public static t23[] values() {
        return (t23[]) b.clone();
    }
}
