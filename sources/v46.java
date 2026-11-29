// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v46 {
    private static final /* synthetic */ v46[] $VALUES;
    public static final t46 Companion;
    public static final v46 ON_ANY;
    public static final v46 ON_CREATE;
    public static final v46 ON_DESTROY;
    public static final v46 ON_PAUSE;
    public static final v46 ON_RESUME;
    public static final v46 ON_START;
    public static final v46 ON_STOP;

    static {
        v46 v46Var = new v46("ON_CREATE", 0);
        ON_CREATE = v46Var;
        v46 v46Var2 = new v46("ON_START", 1);
        ON_START = v46Var2;
        v46 v46Var3 = new v46("ON_RESUME", 2);
        ON_RESUME = v46Var3;
        v46 v46Var4 = new v46("ON_PAUSE", 3);
        ON_PAUSE = v46Var4;
        v46 v46Var5 = new v46("ON_STOP", 4);
        ON_STOP = v46Var5;
        v46 v46Var6 = new v46("ON_DESTROY", 5);
        ON_DESTROY = v46Var6;
        v46 v46Var7 = new v46("ON_ANY", 6);
        ON_ANY = v46Var7;
        $VALUES = new v46[]{v46Var, v46Var2, v46Var3, v46Var4, v46Var5, v46Var6, v46Var7};
        Companion = new t46();
    }

    public static v46 valueOf(String str) {
        return (v46) Enum.valueOf(v46.class, str);
    }

    public static v46[] values() {
        return (v46[]) $VALUES.clone();
    }

    public final w46 a() {
        switch (u46.a[ordinal()]) {
            case 1:
            case 2:
                return w46.c;
            case 3:
            case 4:
                return w46.d;
            case 5:
                return w46.e;
            case 6:
                return w46.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
