// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s46 {
    public static final s46 a;
    public static final s46 b;
    public static final s46 c;
    public static final s46 d;
    public static final /* synthetic */ s46[] e;

    static {
        s46 s46Var = new s46("STATE_FULLY_HIDDEN", 0);
        a = s46Var;
        s46 s46Var2 = new s46("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = s46Var2;
        s46 s46Var3 = new s46("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = s46Var3;
        s46 s46Var4 = new s46("STATE_FULLY_VISIBLE", 3);
        d = s46Var4;
        e = new s46[]{s46Var, s46Var2, s46Var3, s46Var4};
    }

    public static s46 valueOf(String str) {
        return (s46) Enum.valueOf(s46.class, str);
    }

    public static s46[] values() {
        return (s46[]) e.clone();
    }
}
