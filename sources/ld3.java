// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ld3 {
    public static final fg3 a;

    static {
        String str;
        fg3 fg3Var;
        int i = ppb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            af3 af3Var = lr3.a;
            yj5 yj5Var = wo6.a;
            yj5 yj5Var2 = yj5Var.e;
            fg3Var = yj5Var;
            if (yj5Var == null) {
                fg3Var = kd3.w;
            }
        } else {
            fg3Var = kd3.w;
        }
        a = fg3Var;
    }
}
