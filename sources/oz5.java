// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oz5 {
    public static final oz5 a;
    public static final oz5 b;
    public static final oz5 c;
    public static final oz5 d;
    public static final /* synthetic */ oz5[] e;

    static {
        oz5 oz5Var = new oz5("STATE_FULLY_HIDDEN", 0);
        a = oz5Var;
        oz5 oz5Var2 = new oz5("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = oz5Var2;
        oz5 oz5Var3 = new oz5("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = oz5Var3;
        oz5 oz5Var4 = new oz5("STATE_FULLY_VISIBLE", 3);
        d = oz5Var4;
        e = new oz5[]{oz5Var, oz5Var2, oz5Var3, oz5Var4};
    }

    public static oz5 valueOf(String str) {
        return (oz5) Enum.valueOf(oz5.class, str);
    }

    public static oz5[] values() {
        return (oz5[]) e.clone();
    }
}
