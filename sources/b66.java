// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class b66 {
    private static final /* synthetic */ b66[] $VALUES;
    public static final z56 Companion;
    public static final b66 ON_ANY;
    public static final b66 ON_CREATE;
    public static final b66 ON_DESTROY;
    public static final b66 ON_PAUSE;
    public static final b66 ON_RESUME;
    public static final b66 ON_START;
    public static final b66 ON_STOP;

    static {
        b66 b66Var = new b66("ON_CREATE", 0);
        ON_CREATE = b66Var;
        b66 b66Var2 = new b66("ON_START", 1);
        ON_START = b66Var2;
        b66 b66Var3 = new b66("ON_RESUME", 2);
        ON_RESUME = b66Var3;
        b66 b66Var4 = new b66("ON_PAUSE", 3);
        ON_PAUSE = b66Var4;
        b66 b66Var5 = new b66("ON_STOP", 4);
        ON_STOP = b66Var5;
        b66 b66Var6 = new b66("ON_DESTROY", 5);
        ON_DESTROY = b66Var6;
        b66 b66Var7 = new b66("ON_ANY", 6);
        ON_ANY = b66Var7;
        $VALUES = new b66[]{b66Var, b66Var2, b66Var3, b66Var4, b66Var5, b66Var6, b66Var7};
        Companion = new z56();
    }

    public static b66 valueOf(String str) {
        return (b66) Enum.valueOf(b66.class, str);
    }

    public static b66[] values() {
        return (b66[]) $VALUES.clone();
    }

    public final c66 a() {
        switch (a66.a[ordinal()]) {
            case 1:
            case 2:
                return c66.c;
            case 3:
            case 4:
                return c66.d;
            case 5:
                return c66.e;
            case 6:
                return c66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
