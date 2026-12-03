// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ad3 {
    public static final vf3 a;

    static {
        String str;
        vf3 vf3Var;
        int i = xmb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            pe3 pe3Var = cr3.a;
            ei5 ei5Var = ym6.a;
            ei5 ei5Var2 = ei5Var.e;
            vf3Var = ei5Var;
            if (ei5Var == null) {
                vf3Var = zc3.w;
            }
        } else {
            vf3Var = zc3.w;
        }
        a = vf3Var;
    }
}
