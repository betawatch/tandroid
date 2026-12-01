// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class hc3 {
    public static final cf3 a;

    static {
        String str;
        cf3 cf3Var;
        int i = emb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            wd3 wd3Var = iq3.a;
            lh5 lh5Var = gm6.a;
            lh5 lh5Var2 = lh5Var.e;
            cf3Var = lh5Var;
            if (lh5Var == null) {
                cf3Var = gc3.w;
            }
        } else {
            cf3Var = gc3.w;
        }
        a = cf3Var;
    }
}
