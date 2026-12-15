// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h46 {
    public static final h46 a;
    public static final h46 b;
    public static final h46 c;
    public static final h46 d;
    public static final /* synthetic */ h46[] e;

    static {
        h46 h46Var = new h46("STATE_FULLY_HIDDEN", 0);
        a = h46Var;
        h46 h46Var2 = new h46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = h46Var2;
        h46 h46Var3 = new h46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = h46Var3;
        h46 h46Var4 = new h46("STATE_FULLY_VISIBLE", 3);
        d = h46Var4;
        e = new h46[]{h46Var, h46Var2, h46Var3, h46Var4};
    }

    public static h46 valueOf(String str) {
        return (h46) Enum.valueOf(h46.class, str);
    }

    public static h46[] values() {
        return (h46[]) e.clone();
    }
}
