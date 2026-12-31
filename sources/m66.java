// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m66 {
    private static final /* synthetic */ m66[] $VALUES;
    public static final k66 Companion;
    public static final m66 ON_ANY;
    public static final m66 ON_CREATE;
    public static final m66 ON_DESTROY;
    public static final m66 ON_PAUSE;
    public static final m66 ON_RESUME;
    public static final m66 ON_START;
    public static final m66 ON_STOP;

    static {
        m66 m66Var = new m66("ON_CREATE", 0);
        ON_CREATE = m66Var;
        m66 m66Var2 = new m66("ON_START", 1);
        ON_START = m66Var2;
        m66 m66Var3 = new m66("ON_RESUME", 2);
        ON_RESUME = m66Var3;
        m66 m66Var4 = new m66("ON_PAUSE", 3);
        ON_PAUSE = m66Var4;
        m66 m66Var5 = new m66("ON_STOP", 4);
        ON_STOP = m66Var5;
        m66 m66Var6 = new m66("ON_DESTROY", 5);
        ON_DESTROY = m66Var6;
        m66 m66Var7 = new m66("ON_ANY", 6);
        ON_ANY = m66Var7;
        $VALUES = new m66[]{m66Var, m66Var2, m66Var3, m66Var4, m66Var5, m66Var6, m66Var7};
        Companion = new k66();
    }

    public static m66 valueOf(String str) {
        return (m66) Enum.valueOf(m66.class, str);
    }

    public static m66[] values() {
        return (m66[]) $VALUES.clone();
    }

    public final n66 a() {
        switch (l66.a[ordinal()]) {
            case 1:
            case 2:
                return n66.c;
            case 3:
            case 4:
                return n66.d;
            case 5:
                return n66.e;
            case 6:
                return n66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
