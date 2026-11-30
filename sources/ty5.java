// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ty5 {
    public static final ty5 a;
    public static final ty5 b;
    public static final ty5 c;
    public static final ty5 d;
    public static final /* synthetic */ ty5[] e;

    static {
        ty5 ty5Var = new ty5("STATE_FULLY_HIDDEN", 0);
        a = ty5Var;
        ty5 ty5Var2 = new ty5("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = ty5Var2;
        ty5 ty5Var3 = new ty5("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = ty5Var3;
        ty5 ty5Var4 = new ty5("STATE_FULLY_VISIBLE", 3);
        d = ty5Var4;
        e = new ty5[]{ty5Var, ty5Var2, ty5Var3, ty5Var4};
    }

    public static ty5 valueOf(String str) {
        return (ty5) Enum.valueOf(ty5.class, str);
    }

    public static ty5[] values() {
        return (ty5[]) e.clone();
    }
}
