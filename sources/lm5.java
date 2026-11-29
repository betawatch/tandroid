// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lm5 {
    public static final lm5 a;
    public static final lm5 b;
    public static final /* synthetic */ lm5[] c;

    static {
        lm5 lm5Var = new lm5("BACK", 0);
        a = lm5Var;
        lm5 lm5Var2 = new lm5("MENU", 1);
        b = lm5Var2;
        c = new lm5[]{lm5Var, lm5Var2};
    }

    public static lm5 valueOf(String str) {
        return (lm5) Enum.valueOf(lm5.class, str);
    }

    public static lm5[] values() {
        return (lm5[]) c.clone();
    }
}
