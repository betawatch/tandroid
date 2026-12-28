// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t96 {
    private static final /* synthetic */ t96[] $VALUES;
    public static final r96 Companion;
    public static final t96 ON_ANY;
    public static final t96 ON_CREATE;
    public static final t96 ON_DESTROY;
    public static final t96 ON_PAUSE;
    public static final t96 ON_RESUME;
    public static final t96 ON_START;
    public static final t96 ON_STOP;

    static {
        t96 t96Var = new t96("ON_CREATE", 0);
        ON_CREATE = t96Var;
        t96 t96Var2 = new t96("ON_START", 1);
        ON_START = t96Var2;
        t96 t96Var3 = new t96("ON_RESUME", 2);
        ON_RESUME = t96Var3;
        t96 t96Var4 = new t96("ON_PAUSE", 3);
        ON_PAUSE = t96Var4;
        t96 t96Var5 = new t96("ON_STOP", 4);
        ON_STOP = t96Var5;
        t96 t96Var6 = new t96("ON_DESTROY", 5);
        ON_DESTROY = t96Var6;
        t96 t96Var7 = new t96("ON_ANY", 6);
        ON_ANY = t96Var7;
        $VALUES = new t96[]{t96Var, t96Var2, t96Var3, t96Var4, t96Var5, t96Var6, t96Var7};
        Companion = new r96();
    }

    public static t96 valueOf(String str) {
        return (t96) Enum.valueOf(t96.class, str);
    }

    public static t96[] values() {
        return (t96[]) $VALUES.clone();
    }

    public final u96 a() {
        switch (s96.a[ordinal()]) {
            case 1:
            case 2:
                return u96.c;
            case 3:
            case 4:
                return u96.d;
            case 5:
                return u96.e;
            case 6:
                return u96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
