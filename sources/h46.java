// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h46 {
    private static final /* synthetic */ h46[] $VALUES;
    public static final f46 Companion;
    public static final h46 ON_ANY;
    public static final h46 ON_CREATE;
    public static final h46 ON_DESTROY;
    public static final h46 ON_PAUSE;
    public static final h46 ON_RESUME;
    public static final h46 ON_START;
    public static final h46 ON_STOP;

    static {
        h46 h46Var = new h46("ON_CREATE", 0);
        ON_CREATE = h46Var;
        h46 h46Var2 = new h46("ON_START", 1);
        ON_START = h46Var2;
        h46 h46Var3 = new h46("ON_RESUME", 2);
        ON_RESUME = h46Var3;
        h46 h46Var4 = new h46("ON_PAUSE", 3);
        ON_PAUSE = h46Var4;
        h46 h46Var5 = new h46("ON_STOP", 4);
        ON_STOP = h46Var5;
        h46 h46Var6 = new h46("ON_DESTROY", 5);
        ON_DESTROY = h46Var6;
        h46 h46Var7 = new h46("ON_ANY", 6);
        ON_ANY = h46Var7;
        $VALUES = new h46[]{h46Var, h46Var2, h46Var3, h46Var4, h46Var5, h46Var6, h46Var7};
        Companion = new f46();
    }

    public static h46 valueOf(String str) {
        return (h46) Enum.valueOf(h46.class, str);
    }

    public static h46[] values() {
        return (h46[]) $VALUES.clone();
    }

    public final i46 a() {
        switch (g46.a[ordinal()]) {
            case 1:
            case 2:
                return i46.c;
            case 3:
            case 4:
                return i46.d;
            case 5:
                return i46.e;
            case 6:
                return i46.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
