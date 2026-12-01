// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u06 {
    public static final u06 a;
    public static final u06 b;
    public static final u06 c;
    public static final u06 d;
    public static final /* synthetic */ u06[] e;

    static {
        u06 u06Var = new u06("STATE_FULLY_HIDDEN", 0);
        a = u06Var;
        u06 u06Var2 = new u06("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = u06Var2;
        u06 u06Var3 = new u06("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = u06Var3;
        u06 u06Var4 = new u06("STATE_FULLY_VISIBLE", 3);
        d = u06Var4;
        e = new u06[]{u06Var, u06Var2, u06Var3, u06Var4};
    }

    public static u06 valueOf(String str) {
        return (u06) Enum.valueOf(u06.class, str);
    }

    public static u06[] values() {
        return (u06[]) e.clone();
    }
}
