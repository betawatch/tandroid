// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ue6 {
    private static final /* synthetic */ ue6[] $VALUES;
    public static final se6 Companion;
    public static final ue6 ON_ANY;
    public static final ue6 ON_CREATE;
    public static final ue6 ON_DESTROY;
    public static final ue6 ON_PAUSE;
    public static final ue6 ON_RESUME;
    public static final ue6 ON_START;
    public static final ue6 ON_STOP;

    static {
        ue6 ue6Var = new ue6("ON_CREATE", 0);
        ON_CREATE = ue6Var;
        ue6 ue6Var2 = new ue6("ON_START", 1);
        ON_START = ue6Var2;
        ue6 ue6Var3 = new ue6("ON_RESUME", 2);
        ON_RESUME = ue6Var3;
        ue6 ue6Var4 = new ue6("ON_PAUSE", 3);
        ON_PAUSE = ue6Var4;
        ue6 ue6Var5 = new ue6("ON_STOP", 4);
        ON_STOP = ue6Var5;
        ue6 ue6Var6 = new ue6("ON_DESTROY", 5);
        ON_DESTROY = ue6Var6;
        ue6 ue6Var7 = new ue6("ON_ANY", 6);
        ON_ANY = ue6Var7;
        $VALUES = new ue6[]{ue6Var, ue6Var2, ue6Var3, ue6Var4, ue6Var5, ue6Var6, ue6Var7};
        Companion = new se6();
    }

    public static ue6 valueOf(String str) {
        return (ue6) Enum.valueOf(ue6.class, str);
    }

    public static ue6[] values() {
        return (ue6[]) $VALUES.clone();
    }

    public final ve6 a() {
        switch (te6.a[ordinal()]) {
            case 1:
            case 2:
                return ve6.c;
            case 3:
            case 4:
                return ve6.d;
            case 5:
                return ve6.e;
            case 6:
                return ve6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
