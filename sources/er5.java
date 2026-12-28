// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class er5 {
    public static final er5 a;
    public static final er5 b;
    public static final /* synthetic */ er5[] c;

    static {
        er5 er5Var = new er5("BACK", 0);
        a = er5Var;
        er5 er5Var2 = new er5("MENU", 1);
        b = er5Var2;
        c = new er5[]{er5Var, er5Var2};
    }

    public static er5 valueOf(String str) {
        return (er5) Enum.valueOf(er5.class, str);
    }

    public static er5[] values() {
        return (er5[]) c.clone();
    }
}
