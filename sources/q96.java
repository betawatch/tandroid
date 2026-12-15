// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class q96 {
    private static final /* synthetic */ q96[] $VALUES;
    public static final o96 Companion;
    public static final q96 ON_ANY;
    public static final q96 ON_CREATE;
    public static final q96 ON_DESTROY;
    public static final q96 ON_PAUSE;
    public static final q96 ON_RESUME;
    public static final q96 ON_START;
    public static final q96 ON_STOP;

    static {
        q96 q96Var = new q96("ON_CREATE", 0);
        ON_CREATE = q96Var;
        q96 q96Var2 = new q96("ON_START", 1);
        ON_START = q96Var2;
        q96 q96Var3 = new q96("ON_RESUME", 2);
        ON_RESUME = q96Var3;
        q96 q96Var4 = new q96("ON_PAUSE", 3);
        ON_PAUSE = q96Var4;
        q96 q96Var5 = new q96("ON_STOP", 4);
        ON_STOP = q96Var5;
        q96 q96Var6 = new q96("ON_DESTROY", 5);
        ON_DESTROY = q96Var6;
        q96 q96Var7 = new q96("ON_ANY", 6);
        ON_ANY = q96Var7;
        $VALUES = new q96[]{q96Var, q96Var2, q96Var3, q96Var4, q96Var5, q96Var6, q96Var7};
        Companion = new o96();
    }

    public static q96 valueOf(String str) {
        return (q96) Enum.valueOf(q96.class, str);
    }

    public static q96[] values() {
        return (q96[]) $VALUES.clone();
    }

    public final r96 a() {
        switch (p96.a[ordinal()]) {
            case 1:
            case 2:
                return r96.c;
            case 3:
            case 4:
                return r96.d;
            case 5:
                return r96.e;
            case 6:
                return r96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
