// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a46 {
    private static final /* synthetic */ a46[] $VALUES;
    public static final y36 Companion;
    public static final a46 ON_ANY;
    public static final a46 ON_CREATE;
    public static final a46 ON_DESTROY;
    public static final a46 ON_PAUSE;
    public static final a46 ON_RESUME;
    public static final a46 ON_START;
    public static final a46 ON_STOP;

    static {
        a46 a46Var = new a46("ON_CREATE", 0);
        ON_CREATE = a46Var;
        a46 a46Var2 = new a46("ON_START", 1);
        ON_START = a46Var2;
        a46 a46Var3 = new a46("ON_RESUME", 2);
        ON_RESUME = a46Var3;
        a46 a46Var4 = new a46("ON_PAUSE", 3);
        ON_PAUSE = a46Var4;
        a46 a46Var5 = new a46("ON_STOP", 4);
        ON_STOP = a46Var5;
        a46 a46Var6 = new a46("ON_DESTROY", 5);
        ON_DESTROY = a46Var6;
        a46 a46Var7 = new a46("ON_ANY", 6);
        ON_ANY = a46Var7;
        $VALUES = new a46[]{a46Var, a46Var2, a46Var3, a46Var4, a46Var5, a46Var6, a46Var7};
        Companion = new y36();
    }

    public static a46 valueOf(String str) {
        return (a46) Enum.valueOf(a46.class, str);
    }

    public static a46[] values() {
        return (a46[]) $VALUES.clone();
    }

    public final b46 a() {
        switch (z36.a[ordinal()]) {
            case 1:
            case 2:
                return b46.c;
            case 3:
            case 4:
                return b46.d;
            case 5:
                return b46.e;
            case 6:
                return b46.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
