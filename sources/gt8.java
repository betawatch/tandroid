// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gt8 {
    public static final gt8 a;
    public static final gt8 b;
    public static final gt8 c;
    public static final /* synthetic */ gt8[] d;

    static {
        gt8 gt8Var = new gt8("DEFAULT", 0);
        a = gt8Var;
        gt8 gt8Var2 = new gt8("VERY_LOW", 1);
        b = gt8Var2;
        gt8 gt8Var3 = new gt8("HIGHEST", 2);
        c = gt8Var3;
        d = new gt8[]{gt8Var, gt8Var2, gt8Var3};
    }

    public static gt8 valueOf(String str) {
        return (gt8) Enum.valueOf(gt8.class, str);
    }

    public static gt8[] values() {
        return (gt8[]) d.clone();
    }
}
