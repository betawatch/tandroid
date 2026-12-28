// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o46 {
    public static final o46 a;
    public static final o46 b;
    public static final o46 c;
    public static final o46 d;
    public static final /* synthetic */ o46[] e;

    static {
        o46 o46Var = new o46("STATE_FULLY_HIDDEN", 0);
        a = o46Var;
        o46 o46Var2 = new o46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = o46Var2;
        o46 o46Var3 = new o46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = o46Var3;
        o46 o46Var4 = new o46("STATE_FULLY_VISIBLE", 3);
        d = o46Var4;
        e = new o46[]{o46Var, o46Var2, o46Var3, o46Var4};
    }

    public static o46 valueOf(String str) {
        return (o46) Enum.valueOf(o46.class, str);
    }

    public static o46[] values() {
        return (o46[]) e.clone();
    }
}
