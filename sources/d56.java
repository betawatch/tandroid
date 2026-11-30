// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d56 {
    private static final /* synthetic */ d56[] $VALUES;
    public static final b56 Companion;
    public static final d56 ON_ANY;
    public static final d56 ON_CREATE;
    public static final d56 ON_DESTROY;
    public static final d56 ON_PAUSE;
    public static final d56 ON_RESUME;
    public static final d56 ON_START;
    public static final d56 ON_STOP;

    static {
        d56 d56Var = new d56("ON_CREATE", 0);
        ON_CREATE = d56Var;
        d56 d56Var2 = new d56("ON_START", 1);
        ON_START = d56Var2;
        d56 d56Var3 = new d56("ON_RESUME", 2);
        ON_RESUME = d56Var3;
        d56 d56Var4 = new d56("ON_PAUSE", 3);
        ON_PAUSE = d56Var4;
        d56 d56Var5 = new d56("ON_STOP", 4);
        ON_STOP = d56Var5;
        d56 d56Var6 = new d56("ON_DESTROY", 5);
        ON_DESTROY = d56Var6;
        d56 d56Var7 = new d56("ON_ANY", 6);
        ON_ANY = d56Var7;
        $VALUES = new d56[]{d56Var, d56Var2, d56Var3, d56Var4, d56Var5, d56Var6, d56Var7};
        Companion = new b56();
    }

    public static d56 valueOf(String str) {
        return (d56) Enum.valueOf(d56.class, str);
    }

    public static d56[] values() {
        return (d56[]) $VALUES.clone();
    }

    public final e56 a() {
        switch (c56.a[ordinal()]) {
            case 1:
            case 2:
                return e56.c;
            case 3:
            case 4:
                return e56.d;
            case 5:
                return e56.e;
            case 6:
                return e56.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
