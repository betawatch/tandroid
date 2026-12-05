// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g76 {
    public static final g76 a;
    public static final g76 b;
    public static final g76 c;
    public static final g76 d;
    public static final g76 e;
    public static final /* synthetic */ g76[] f;

    static {
        g76 g76Var = new g76("DESTROYED", 0);
        a = g76Var;
        g76 g76Var2 = new g76("INITIALIZED", 1);
        b = g76Var2;
        g76 g76Var3 = new g76("CREATED", 2);
        c = g76Var3;
        g76 g76Var4 = new g76("STARTED", 3);
        d = g76Var4;
        g76 g76Var5 = new g76("RESUMED", 4);
        e = g76Var5;
        f = new g76[]{g76Var, g76Var2, g76Var3, g76Var4, g76Var5};
    }

    public static g76 valueOf(String str) {
        return (g76) Enum.valueOf(g76.class, str);
    }

    public static g76[] values() {
        return (g76[]) f.clone();
    }
}
