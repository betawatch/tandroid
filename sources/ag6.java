// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ag6 {
    private static final /* synthetic */ ag6[] $VALUES;
    public static final yf6 Companion;
    public static final ag6 ON_ANY;
    public static final ag6 ON_CREATE;
    public static final ag6 ON_DESTROY;
    public static final ag6 ON_PAUSE;
    public static final ag6 ON_RESUME;
    public static final ag6 ON_START;
    public static final ag6 ON_STOP;

    static {
        ag6 ag6Var = new ag6("ON_CREATE", 0);
        ON_CREATE = ag6Var;
        ag6 ag6Var2 = new ag6("ON_START", 1);
        ON_START = ag6Var2;
        ag6 ag6Var3 = new ag6("ON_RESUME", 2);
        ON_RESUME = ag6Var3;
        ag6 ag6Var4 = new ag6("ON_PAUSE", 3);
        ON_PAUSE = ag6Var4;
        ag6 ag6Var5 = new ag6("ON_STOP", 4);
        ON_STOP = ag6Var5;
        ag6 ag6Var6 = new ag6("ON_DESTROY", 5);
        ON_DESTROY = ag6Var6;
        ag6 ag6Var7 = new ag6("ON_ANY", 6);
        ON_ANY = ag6Var7;
        $VALUES = new ag6[]{ag6Var, ag6Var2, ag6Var3, ag6Var4, ag6Var5, ag6Var6, ag6Var7};
        Companion = new yf6();
    }

    public static ag6 valueOf(String str) {
        return (ag6) Enum.valueOf(ag6.class, str);
    }

    public static ag6[] values() {
        return (ag6[]) $VALUES.clone();
    }

    public final bg6 a() {
        switch (zf6.a[ordinal()]) {
            case 1:
            case 2:
                return bg6.c;
            case 3:
            case 4:
                return bg6.d;
            case 5:
                return bg6.e;
            case 6:
                return bg6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
