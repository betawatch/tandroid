// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r86 {
    private static final /* synthetic */ r86[] $VALUES;
    public static final p86 Companion;
    public static final r86 ON_ANY;
    public static final r86 ON_CREATE;
    public static final r86 ON_DESTROY;
    public static final r86 ON_PAUSE;
    public static final r86 ON_RESUME;
    public static final r86 ON_START;
    public static final r86 ON_STOP;

    static {
        r86 r86Var = new r86("ON_CREATE", 0);
        ON_CREATE = r86Var;
        r86 r86Var2 = new r86("ON_START", 1);
        ON_START = r86Var2;
        r86 r86Var3 = new r86("ON_RESUME", 2);
        ON_RESUME = r86Var3;
        r86 r86Var4 = new r86("ON_PAUSE", 3);
        ON_PAUSE = r86Var4;
        r86 r86Var5 = new r86("ON_STOP", 4);
        ON_STOP = r86Var5;
        r86 r86Var6 = new r86("ON_DESTROY", 5);
        ON_DESTROY = r86Var6;
        r86 r86Var7 = new r86("ON_ANY", 6);
        ON_ANY = r86Var7;
        $VALUES = new r86[]{r86Var, r86Var2, r86Var3, r86Var4, r86Var5, r86Var6, r86Var7};
        Companion = new p86();
    }

    public static r86 valueOf(String str) {
        return (r86) Enum.valueOf(r86.class, str);
    }

    public static r86[] values() {
        return (r86[]) $VALUES.clone();
    }

    public final s86 a() {
        switch (q86.a[ordinal()]) {
            case 1:
            case 2:
                return s86.c;
            case 3:
            case 4:
                return s86.d;
            case 5:
                return s86.e;
            case 6:
                return s86.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
