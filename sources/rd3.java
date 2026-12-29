// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rd3 {
    public static final hh3 a;

    static {
        String str;
        hh3 hh3Var;
        int i = prb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            kf3 kf3Var = rs3.a;
            bl5 bl5Var = sq6.a;
            bl5 bl5Var2 = bl5Var.e;
            hh3Var = bl5Var;
            if (bl5Var == null) {
                hh3Var = qd3.w;
            }
        } else {
            hh3Var = qd3.w;
        }
        a = hh3Var;
    }
}
