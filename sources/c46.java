// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c46 {
    public static final c46 a;
    public static final c46 b;
    public static final c46 c;
    public static final c46 d;
    public static final /* synthetic */ c46[] e;

    static {
        c46 c46Var = new c46("STATE_FULLY_HIDDEN", 0);
        a = c46Var;
        c46 c46Var2 = new c46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = c46Var2;
        c46 c46Var3 = new c46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = c46Var3;
        c46 c46Var4 = new c46("STATE_FULLY_VISIBLE", 3);
        d = c46Var4;
        e = new c46[]{c46Var, c46Var2, c46Var3, c46Var4};
    }

    public static c46 valueOf(String str) {
        return (c46) Enum.valueOf(c46.class, str);
    }

    public static c46[] values() {
        return (c46[]) e.clone();
    }
}
