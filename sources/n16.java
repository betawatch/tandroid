// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n16 {
    public static final n16 a;
    public static final n16 b;
    public static final n16 c;
    public static final n16 d;
    public static final /* synthetic */ n16[] e;

    static {
        n16 n16Var = new n16("STATE_FULLY_HIDDEN", 0);
        a = n16Var;
        n16 n16Var2 = new n16("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = n16Var2;
        n16 n16Var3 = new n16("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = n16Var3;
        n16 n16Var4 = new n16("STATE_FULLY_VISIBLE", 3);
        d = n16Var4;
        e = new n16[]{n16Var, n16Var2, n16Var3, n16Var4};
    }

    public static n16 valueOf(String str) {
        return (n16) Enum.valueOf(n16.class, str);
    }

    public static n16[] values() {
        return (n16[]) e.clone();
    }
}
