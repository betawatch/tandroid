// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class o96 {
    private static final /* synthetic */ o96[] $VALUES;
    public static final m96 Companion;
    public static final o96 ON_ANY;
    public static final o96 ON_CREATE;
    public static final o96 ON_DESTROY;
    public static final o96 ON_PAUSE;
    public static final o96 ON_RESUME;
    public static final o96 ON_START;
    public static final o96 ON_STOP;

    static {
        o96 o96Var = new o96("ON_CREATE", 0);
        ON_CREATE = o96Var;
        o96 o96Var2 = new o96("ON_START", 1);
        ON_START = o96Var2;
        o96 o96Var3 = new o96("ON_RESUME", 2);
        ON_RESUME = o96Var3;
        o96 o96Var4 = new o96("ON_PAUSE", 3);
        ON_PAUSE = o96Var4;
        o96 o96Var5 = new o96("ON_STOP", 4);
        ON_STOP = o96Var5;
        o96 o96Var6 = new o96("ON_DESTROY", 5);
        ON_DESTROY = o96Var6;
        o96 o96Var7 = new o96("ON_ANY", 6);
        ON_ANY = o96Var7;
        $VALUES = new o96[]{o96Var, o96Var2, o96Var3, o96Var4, o96Var5, o96Var6, o96Var7};
        Companion = new m96();
    }

    public static o96 valueOf(String str) {
        return (o96) Enum.valueOf(o96.class, str);
    }

    public static o96[] values() {
        return (o96[]) $VALUES.clone();
    }

    public final p96 a() {
        switch (n96.a[ordinal()]) {
            case 1:
            case 2:
                return p96.c;
            case 3:
            case 4:
                return p96.d;
            case 5:
                return p96.e;
            case 6:
                return p96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
