// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p86 {
    private static final /* synthetic */ p86[] $VALUES;
    public static final n86 Companion;
    public static final p86 ON_ANY;
    public static final p86 ON_CREATE;
    public static final p86 ON_DESTROY;
    public static final p86 ON_PAUSE;
    public static final p86 ON_RESUME;
    public static final p86 ON_START;
    public static final p86 ON_STOP;

    static {
        p86 p86Var = new p86("ON_CREATE", 0);
        ON_CREATE = p86Var;
        p86 p86Var2 = new p86("ON_START", 1);
        ON_START = p86Var2;
        p86 p86Var3 = new p86("ON_RESUME", 2);
        ON_RESUME = p86Var3;
        p86 p86Var4 = new p86("ON_PAUSE", 3);
        ON_PAUSE = p86Var4;
        p86 p86Var5 = new p86("ON_STOP", 4);
        ON_STOP = p86Var5;
        p86 p86Var6 = new p86("ON_DESTROY", 5);
        ON_DESTROY = p86Var6;
        p86 p86Var7 = new p86("ON_ANY", 6);
        ON_ANY = p86Var7;
        $VALUES = new p86[]{p86Var, p86Var2, p86Var3, p86Var4, p86Var5, p86Var6, p86Var7};
        Companion = new n86();
    }

    public static p86 valueOf(String str) {
        return (p86) Enum.valueOf(p86.class, str);
    }

    public static p86[] values() {
        return (p86[]) $VALUES.clone();
    }

    public final q86 a() {
        switch (o86.a[ordinal()]) {
            case 1:
            case 2:
                return q86.c;
            case 3:
            case 4:
                return q86.d;
            case 5:
                return q86.e;
            case 6:
                return q86.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
