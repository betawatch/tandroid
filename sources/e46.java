// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e46 {
    public static final e46 a;
    public static final e46 b;
    public static final e46 c;
    public static final e46 d;
    public static final /* synthetic */ e46[] e;

    static {
        e46 e46Var = new e46("STATE_FULLY_HIDDEN", 0);
        a = e46Var;
        e46 e46Var2 = new e46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = e46Var2;
        e46 e46Var3 = new e46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = e46Var3;
        e46 e46Var4 = new e46("STATE_FULLY_VISIBLE", 3);
        d = e46Var4;
        e = new e46[]{e46Var, e46Var2, e46Var3, e46Var4};
    }

    public static e46 valueOf(String str) {
        return (e46) Enum.valueOf(e46.class, str);
    }

    public static e46[] values() {
        return (e46[]) e.clone();
    }
}
