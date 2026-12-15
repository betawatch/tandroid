// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n96 {
    private static final /* synthetic */ n96[] $VALUES;
    public static final l96 Companion;
    public static final n96 ON_ANY;
    public static final n96 ON_CREATE;
    public static final n96 ON_DESTROY;
    public static final n96 ON_PAUSE;
    public static final n96 ON_RESUME;
    public static final n96 ON_START;
    public static final n96 ON_STOP;

    static {
        n96 n96Var = new n96("ON_CREATE", 0);
        ON_CREATE = n96Var;
        n96 n96Var2 = new n96("ON_START", 1);
        ON_START = n96Var2;
        n96 n96Var3 = new n96("ON_RESUME", 2);
        ON_RESUME = n96Var3;
        n96 n96Var4 = new n96("ON_PAUSE", 3);
        ON_PAUSE = n96Var4;
        n96 n96Var5 = new n96("ON_STOP", 4);
        ON_STOP = n96Var5;
        n96 n96Var6 = new n96("ON_DESTROY", 5);
        ON_DESTROY = n96Var6;
        n96 n96Var7 = new n96("ON_ANY", 6);
        ON_ANY = n96Var7;
        $VALUES = new n96[]{n96Var, n96Var2, n96Var3, n96Var4, n96Var5, n96Var6, n96Var7};
        Companion = new l96();
    }

    public static n96 valueOf(String str) {
        return (n96) Enum.valueOf(n96.class, str);
    }

    public static n96[] values() {
        return (n96[]) $VALUES.clone();
    }

    public final o96 a() {
        switch (m96.a[ordinal()]) {
            case 1:
            case 2:
                return o96.c;
            case 3:
            case 4:
                return o96.d;
            case 5:
                return o96.e;
            case 6:
                return o96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
