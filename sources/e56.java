// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e56 {
    public static final e56 a;
    public static final e56 b;
    public static final e56 c;
    public static final e56 d;
    public static final e56 e;
    public static final /* synthetic */ e56[] f;

    static {
        e56 e56Var = new e56("DESTROYED", 0);
        a = e56Var;
        e56 e56Var2 = new e56("INITIALIZED", 1);
        b = e56Var2;
        e56 e56Var3 = new e56("CREATED", 2);
        c = e56Var3;
        e56 e56Var4 = new e56("STARTED", 3);
        d = e56Var4;
        e56 e56Var5 = new e56("RESUMED", 4);
        e = e56Var5;
        f = new e56[]{e56Var, e56Var2, e56Var3, e56Var4, e56Var5};
    }

    public static e56 valueOf(String str) {
        return (e56) Enum.valueOf(e56.class, str);
    }

    public static e56[] values() {
        return (e56[]) f.clone();
    }
}
