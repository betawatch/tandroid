// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mv8 {
    public static final mv8 a;
    public static final mv8 b;
    public static final mv8 c;
    public static final /* synthetic */ mv8[] d;

    static {
        mv8 mv8Var = new mv8("DEFAULT", 0);
        a = mv8Var;
        mv8 mv8Var2 = new mv8("VERY_LOW", 1);
        b = mv8Var2;
        mv8 mv8Var3 = new mv8("HIGHEST", 2);
        c = mv8Var3;
        d = new mv8[]{mv8Var, mv8Var2, mv8Var3};
    }

    public static mv8 valueOf(String str) {
        return (mv8) Enum.valueOf(mv8.class, str);
    }

    public static mv8[] values() {
        return (mv8[]) d.clone();
    }
}
