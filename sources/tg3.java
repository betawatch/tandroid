// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class tg3 {
    public static final ik3 a;

    static {
        String str;
        ik3 ik3Var;
        int i = g0c.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            ki3 ki3Var = vv3.a;
            sq5 sq5Var = jw6.a;
            sq5 sq5Var2 = sq5Var.e;
            ik3Var = sq5Var;
            if (sq5Var == null) {
                ik3Var = sg3.w;
            }
        } else {
            ik3Var = sg3.w;
        }
        a = ik3Var;
    }
}
