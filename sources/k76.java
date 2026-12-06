// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k76 {
    private static final /* synthetic */ k76[] $VALUES;
    public static final i76 Companion;
    public static final k76 ON_ANY;
    public static final k76 ON_CREATE;
    public static final k76 ON_DESTROY;
    public static final k76 ON_PAUSE;
    public static final k76 ON_RESUME;
    public static final k76 ON_START;
    public static final k76 ON_STOP;

    static {
        k76 k76Var = new k76("ON_CREATE", 0);
        ON_CREATE = k76Var;
        k76 k76Var2 = new k76("ON_START", 1);
        ON_START = k76Var2;
        k76 k76Var3 = new k76("ON_RESUME", 2);
        ON_RESUME = k76Var3;
        k76 k76Var4 = new k76("ON_PAUSE", 3);
        ON_PAUSE = k76Var4;
        k76 k76Var5 = new k76("ON_STOP", 4);
        ON_STOP = k76Var5;
        k76 k76Var6 = new k76("ON_DESTROY", 5);
        ON_DESTROY = k76Var6;
        k76 k76Var7 = new k76("ON_ANY", 6);
        ON_ANY = k76Var7;
        $VALUES = new k76[]{k76Var, k76Var2, k76Var3, k76Var4, k76Var5, k76Var6, k76Var7};
        Companion = new i76();
    }

    public static k76 valueOf(String str) {
        return (k76) Enum.valueOf(k76.class, str);
    }

    public static k76[] values() {
        return (k76[]) $VALUES.clone();
    }

    public final l76 a() {
        switch (j76.a[ordinal()]) {
            case 1:
            case 2:
                return l76.c;
            case 3:
            case 4:
                return l76.d;
            case 5:
                return l76.e;
            case 6:
                return l76.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
