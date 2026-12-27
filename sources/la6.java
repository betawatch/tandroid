// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class la6 {
    public static final la6 a;
    public static final la6 b;
    public static final la6 c;
    public static final la6 d;
    public static final /* synthetic */ la6[] e;

    static {
        la6 la6Var = new la6("STATE_FULLY_HIDDEN", 0);
        a = la6Var;
        la6 la6Var2 = new la6("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = la6Var2;
        la6 la6Var3 = new la6("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = la6Var3;
        la6 la6Var4 = new la6("STATE_FULLY_VISIBLE", 3);
        d = la6Var4;
        e = new la6[]{la6Var, la6Var2, la6Var3, la6Var4};
    }

    public static la6 valueOf(String str) {
        return (la6) Enum.valueOf(la6.class, str);
    }

    public static la6[] values() {
        return (la6[]) e.clone();
    }
}
