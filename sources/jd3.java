// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class jd3 {
    public static final eg3 a;

    static {
        String str;
        eg3 eg3Var;
        int i = lpb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            ye3 ye3Var = kr3.a;
            xj5 xj5Var = vo6.a;
            xj5 xj5Var2 = xj5Var.e;
            eg3Var = xj5Var;
            if (xj5Var == null) {
                eg3Var = id3.w;
            }
        } else {
            eg3Var = id3.w;
        }
        a = eg3Var;
    }
}
