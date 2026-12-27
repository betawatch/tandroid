// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q39 {
    public static final q39 a;
    public static final q39 b;
    public static final q39 c;
    public static final /* synthetic */ q39[] d;

    static {
        q39 q39Var = new q39("DEFAULT", 0);
        a = q39Var;
        q39 q39Var2 = new q39("VERY_LOW", 1);
        b = q39Var2;
        q39 q39Var3 = new q39("HIGHEST", 2);
        c = q39Var3;
        d = new q39[]{q39Var, q39Var2, q39Var3};
    }

    public static q39 valueOf(String str) {
        return (q39) Enum.valueOf(q39.class, str);
    }

    public static q39[] values() {
        return (q39[]) d.clone();
    }
}
