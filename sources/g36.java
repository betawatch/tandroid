// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g36 {
    public static final g36 a;
    public static final g36 b;
    public static final g36 c;
    public static final g36 d;
    public static final /* synthetic */ g36[] e;

    static {
        g36 g36Var = new g36("STATE_FULLY_HIDDEN", 0);
        a = g36Var;
        g36 g36Var2 = new g36("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = g36Var2;
        g36 g36Var3 = new g36("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = g36Var3;
        g36 g36Var4 = new g36("STATE_FULLY_VISIBLE", 3);
        d = g36Var4;
        e = new g36[]{g36Var, g36Var2, g36Var3, g36Var4};
    }

    public static g36 valueOf(String str) {
        return (g36) Enum.valueOf(g36.class, str);
    }

    public static g36[] values() {
        return (g36[]) e.clone();
    }
}
