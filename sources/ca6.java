// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ca6 {
    private static final /* synthetic */ ca6[] $VALUES;
    public static final aa6 Companion;
    public static final ca6 ON_ANY;
    public static final ca6 ON_CREATE;
    public static final ca6 ON_DESTROY;
    public static final ca6 ON_PAUSE;
    public static final ca6 ON_RESUME;
    public static final ca6 ON_START;
    public static final ca6 ON_STOP;

    static {
        ca6 ca6Var = new ca6("ON_CREATE", 0);
        ON_CREATE = ca6Var;
        ca6 ca6Var2 = new ca6("ON_START", 1);
        ON_START = ca6Var2;
        ca6 ca6Var3 = new ca6("ON_RESUME", 2);
        ON_RESUME = ca6Var3;
        ca6 ca6Var4 = new ca6("ON_PAUSE", 3);
        ON_PAUSE = ca6Var4;
        ca6 ca6Var5 = new ca6("ON_STOP", 4);
        ON_STOP = ca6Var5;
        ca6 ca6Var6 = new ca6("ON_DESTROY", 5);
        ON_DESTROY = ca6Var6;
        ca6 ca6Var7 = new ca6("ON_ANY", 6);
        ON_ANY = ca6Var7;
        $VALUES = new ca6[]{ca6Var, ca6Var2, ca6Var3, ca6Var4, ca6Var5, ca6Var6, ca6Var7};
        Companion = new aa6();
    }

    public static ca6 valueOf(String str) {
        return (ca6) Enum.valueOf(ca6.class, str);
    }

    public static ca6[] values() {
        return (ca6[]) $VALUES.clone();
    }

    public final da6 a() {
        switch (ba6.a[ordinal()]) {
            case 1:
            case 2:
                return da6.c;
            case 3:
            case 4:
                return da6.d;
            case 5:
                return da6.e;
            case 6:
                return da6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
