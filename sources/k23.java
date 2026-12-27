// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k23 {
    public static final k23 a;
    public static final /* synthetic */ k23[] b;

    static {
        k23 k23Var = new k23("COROUTINE_SUSPENDED", 0);
        a = k23Var;
        b = new k23[]{k23Var, new k23("UNDECIDED", 1), new k23("RESUMED", 2)};
    }

    public static k23 valueOf(String str) {
        return (k23) Enum.valueOf(k23.class, str);
    }

    public static k23[] values() {
        return (k23[]) b.clone();
    }
}
