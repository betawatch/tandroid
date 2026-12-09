// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g21 {
    public static final g21 a;
    public static final g21 b;
    public static final g21 c;
    public static final /* synthetic */ g21[] d;

    static {
        g21 g21Var = new g21("SUSPEND", 0);
        a = g21Var;
        g21 g21Var2 = new g21("DROP_OLDEST", 1);
        b = g21Var2;
        g21 g21Var3 = new g21("DROP_LATEST", 2);
        c = g21Var3;
        d = new g21[]{g21Var, g21Var2, g21Var3};
    }

    public static g21 valueOf(String str) {
        return (g21) Enum.valueOf(g21.class, str);
    }

    public static g21[] values() {
        return (g21[]) d.clone();
    }
}
