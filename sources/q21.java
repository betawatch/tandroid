// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q21 {
    public static final q21 a;
    public static final q21 b;
    public static final q21 c;
    public static final /* synthetic */ q21[] d;

    static {
        q21 q21Var = new q21("SUSPEND", 0);
        a = q21Var;
        q21 q21Var2 = new q21("DROP_OLDEST", 1);
        b = q21Var2;
        q21 q21Var3 = new q21("DROP_LATEST", 2);
        c = q21Var3;
        d = new q21[]{q21Var, q21Var2, q21Var3};
    }

    public static q21 valueOf(String str) {
        return (q21) Enum.valueOf(q21.class, str);
    }

    public static q21[] values() {
        return (q21[]) d.clone();
    }
}
