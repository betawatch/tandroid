// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p46 {
    public static final p46 a;
    public static final p46 b;
    public static final p46 c;
    public static final p46 d;
    public static final /* synthetic */ p46[] e;

    static {
        p46 p46Var = new p46("STATE_FULLY_HIDDEN", 0);
        a = p46Var;
        p46 p46Var2 = new p46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = p46Var2;
        p46 p46Var3 = new p46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = p46Var3;
        p46 p46Var4 = new p46("STATE_FULLY_VISIBLE", 3);
        d = p46Var4;
        e = new p46[]{p46Var, p46Var2, p46Var3, p46Var4};
    }

    public static p46 valueOf(String str) {
        return (p46) Enum.valueOf(p46.class, str);
    }

    public static p46[] values() {
        return (p46[]) e.clone();
    }
}
