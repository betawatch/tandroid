// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dp8 {
    public static final dp8 a;
    public static final dp8 b;
    public static final dp8 c;
    public static final /* synthetic */ dp8[] d;

    static {
        dp8 dp8Var = new dp8("DEFAULT", 0);
        a = dp8Var;
        dp8 dp8Var2 = new dp8("VERY_LOW", 1);
        b = dp8Var2;
        dp8 dp8Var3 = new dp8("HIGHEST", 2);
        c = dp8Var3;
        d = new dp8[]{dp8Var, dp8Var2, dp8Var3};
    }

    public static dp8 valueOf(String str) {
        return (dp8) Enum.valueOf(dp8.class, str);
    }

    public static dp8[] values() {
        return (dp8[]) d.clone();
    }
}
