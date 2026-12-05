// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class f76 {
    private static final /* synthetic */ f76[] $VALUES;
    public static final d76 Companion;
    public static final f76 ON_ANY;
    public static final f76 ON_CREATE;
    public static final f76 ON_DESTROY;
    public static final f76 ON_PAUSE;
    public static final f76 ON_RESUME;
    public static final f76 ON_START;
    public static final f76 ON_STOP;

    static {
        f76 f76Var = new f76("ON_CREATE", 0);
        ON_CREATE = f76Var;
        f76 f76Var2 = new f76("ON_START", 1);
        ON_START = f76Var2;
        f76 f76Var3 = new f76("ON_RESUME", 2);
        ON_RESUME = f76Var3;
        f76 f76Var4 = new f76("ON_PAUSE", 3);
        ON_PAUSE = f76Var4;
        f76 f76Var5 = new f76("ON_STOP", 4);
        ON_STOP = f76Var5;
        f76 f76Var6 = new f76("ON_DESTROY", 5);
        ON_DESTROY = f76Var6;
        f76 f76Var7 = new f76("ON_ANY", 6);
        ON_ANY = f76Var7;
        $VALUES = new f76[]{f76Var, f76Var2, f76Var3, f76Var4, f76Var5, f76Var6, f76Var7};
        Companion = new d76();
    }

    public static f76 valueOf(String str) {
        return (f76) Enum.valueOf(f76.class, str);
    }

    public static f76[] values() {
        return (f76[]) $VALUES.clone();
    }

    public final g76 a() {
        switch (e76.a[ordinal()]) {
            case 1:
            case 2:
                return g76.c;
            case 3:
            case 4:
                return g76.d;
            case 5:
                return g76.e;
            case 6:
                return g76.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
