// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f46 {
    public static final f46 a;
    public static final f46 b;
    public static final f46 c;
    public static final f46 d;
    public static final /* synthetic */ f46[] e;

    static {
        f46 f46Var = new f46("STATE_FULLY_HIDDEN", 0);
        a = f46Var;
        f46 f46Var2 = new f46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = f46Var2;
        f46 f46Var3 = new f46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = f46Var3;
        f46 f46Var4 = new f46("STATE_FULLY_VISIBLE", 3);
        d = f46Var4;
        e = new f46[]{f46Var, f46Var2, f46Var3, f46Var4};
    }

    public static f46 valueOf(String str) {
        return (f46) Enum.valueOf(f46.class, str);
    }

    public static f46[] values() {
        return (f46[]) e.clone();
    }
}
