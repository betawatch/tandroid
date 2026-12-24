// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dg6 {
    private static final /* synthetic */ dg6[] $VALUES;
    public static final bg6 Companion;
    public static final dg6 ON_ANY;
    public static final dg6 ON_CREATE;
    public static final dg6 ON_DESTROY;
    public static final dg6 ON_PAUSE;
    public static final dg6 ON_RESUME;
    public static final dg6 ON_START;
    public static final dg6 ON_STOP;

    static {
        dg6 dg6Var = new dg6("ON_CREATE", 0);
        ON_CREATE = dg6Var;
        dg6 dg6Var2 = new dg6("ON_START", 1);
        ON_START = dg6Var2;
        dg6 dg6Var3 = new dg6("ON_RESUME", 2);
        ON_RESUME = dg6Var3;
        dg6 dg6Var4 = new dg6("ON_PAUSE", 3);
        ON_PAUSE = dg6Var4;
        dg6 dg6Var5 = new dg6("ON_STOP", 4);
        ON_STOP = dg6Var5;
        dg6 dg6Var6 = new dg6("ON_DESTROY", 5);
        ON_DESTROY = dg6Var6;
        dg6 dg6Var7 = new dg6("ON_ANY", 6);
        ON_ANY = dg6Var7;
        $VALUES = new dg6[]{dg6Var, dg6Var2, dg6Var3, dg6Var4, dg6Var5, dg6Var6, dg6Var7};
        Companion = new bg6();
    }

    public static dg6 valueOf(String str) {
        return (dg6) Enum.valueOf(dg6.class, str);
    }

    public static dg6[] values() {
        return (dg6[]) $VALUES.clone();
    }

    public final eg6 a() {
        switch (cg6.a[ordinal()]) {
            case 1:
            case 2:
                return eg6.c;
            case 3:
            case 4:
                return eg6.d;
            case 5:
                return eg6.e;
            case 6:
                return eg6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
