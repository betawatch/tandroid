// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tv3 {
    public static final tv3 a;
    public static final tv3 b;
    public static final tv3 c;
    public static final /* synthetic */ tv3[] d;

    static {
        tv3 tv3Var = new tv3("NONE", 0);
        a = tv3Var;
        tv3 tv3Var2 = new tv3("VERTICAL", 1);
        b = tv3Var2;
        tv3 tv3Var3 = new tv3("FULL", 2);
        c = tv3Var3;
        d = new tv3[]{tv3Var, tv3Var2, tv3Var3};
    }

    public static tv3 valueOf(String str) {
        return (tv3) Enum.valueOf(tv3.class, str);
    }

    public static tv3[] values() {
        return (tv3[]) d.clone();
    }
}
