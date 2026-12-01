// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class a66 {
    private static final /* synthetic */ a66[] $VALUES;
    public static final y56 Companion;
    public static final a66 ON_ANY;
    public static final a66 ON_CREATE;
    public static final a66 ON_DESTROY;
    public static final a66 ON_PAUSE;
    public static final a66 ON_RESUME;
    public static final a66 ON_START;
    public static final a66 ON_STOP;

    static {
        a66 a66Var = new a66("ON_CREATE", 0);
        ON_CREATE = a66Var;
        a66 a66Var2 = new a66("ON_START", 1);
        ON_START = a66Var2;
        a66 a66Var3 = new a66("ON_RESUME", 2);
        ON_RESUME = a66Var3;
        a66 a66Var4 = new a66("ON_PAUSE", 3);
        ON_PAUSE = a66Var4;
        a66 a66Var5 = new a66("ON_STOP", 4);
        ON_STOP = a66Var5;
        a66 a66Var6 = new a66("ON_DESTROY", 5);
        ON_DESTROY = a66Var6;
        a66 a66Var7 = new a66("ON_ANY", 6);
        ON_ANY = a66Var7;
        $VALUES = new a66[]{a66Var, a66Var2, a66Var3, a66Var4, a66Var5, a66Var6, a66Var7};
        Companion = new y56();
    }

    public static a66 valueOf(String str) {
        return (a66) Enum.valueOf(a66.class, str);
    }

    public static a66[] values() {
        return (a66[]) $VALUES.clone();
    }

    public final b66 a() {
        switch (z56.a[ordinal()]) {
            case 1:
            case 2:
                return b66.c;
            case 3:
            case 4:
                return b66.d;
            case 5:
                return b66.e;
            case 6:
                return b66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
