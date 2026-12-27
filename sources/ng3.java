// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ng3 {
    public static final bk3 a;

    static {
        String str;
        bk3 bk3Var;
        int i = g1c.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            di3 di3Var = rv3.a;
            nq5 nq5Var = fw6.a;
            nq5 nq5Var2 = nq5Var.e;
            bk3Var = nq5Var;
            if (nq5Var == null) {
                bk3Var = mg3.w;
            }
        } else {
            bk3Var = mg3.w;
        }
        a = bk3Var;
    }
}
