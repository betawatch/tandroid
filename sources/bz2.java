// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bz2 {
    public static final bz2 a;
    public static final /* synthetic */ bz2[] b;

    static {
        bz2 bz2Var = new bz2("COROUTINE_SUSPENDED", 0);
        a = bz2Var;
        b = new bz2[]{bz2Var, new bz2("UNDECIDED", 1), new bz2("RESUMED", 2)};
    }

    public static bz2 valueOf(String str) {
        return (bz2) Enum.valueOf(bz2.class, str);
    }

    public static bz2[] values() {
        return (bz2[]) b.clone();
    }
}
