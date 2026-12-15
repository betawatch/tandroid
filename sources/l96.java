// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l96 {
    private static final /* synthetic */ l96[] $VALUES;
    public static final j96 Companion;
    public static final l96 ON_ANY;
    public static final l96 ON_CREATE;
    public static final l96 ON_DESTROY;
    public static final l96 ON_PAUSE;
    public static final l96 ON_RESUME;
    public static final l96 ON_START;
    public static final l96 ON_STOP;

    static {
        l96 l96Var = new l96("ON_CREATE", 0);
        ON_CREATE = l96Var;
        l96 l96Var2 = new l96("ON_START", 1);
        ON_START = l96Var2;
        l96 l96Var3 = new l96("ON_RESUME", 2);
        ON_RESUME = l96Var3;
        l96 l96Var4 = new l96("ON_PAUSE", 3);
        ON_PAUSE = l96Var4;
        l96 l96Var5 = new l96("ON_STOP", 4);
        ON_STOP = l96Var5;
        l96 l96Var6 = new l96("ON_DESTROY", 5);
        ON_DESTROY = l96Var6;
        l96 l96Var7 = new l96("ON_ANY", 6);
        ON_ANY = l96Var7;
        $VALUES = new l96[]{l96Var, l96Var2, l96Var3, l96Var4, l96Var5, l96Var6, l96Var7};
        Companion = new j96();
    }

    public static l96 valueOf(String str) {
        return (l96) Enum.valueOf(l96.class, str);
    }

    public static l96[] values() {
        return (l96[]) $VALUES.clone();
    }

    public final m96 a() {
        switch (k96.a[ordinal()]) {
            case 1:
            case 2:
                return m96.c;
            case 3:
            case 4:
                return m96.d;
            case 5:
                return m96.e;
            case 6:
                return m96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
