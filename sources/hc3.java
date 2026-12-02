// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class hc3 {
    public static final cf3 a;

    static {
        String str;
        cf3 cf3Var;
        int i = fmb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            wd3 wd3Var = hq3.a;
            kh5 kh5Var = fm6.a;
            kh5 kh5Var2 = kh5Var.e;
            cf3Var = kh5Var;
            if (kh5Var == null) {
                cf3Var = gc3.w;
            }
        } else {
            cf3Var = gc3.w;
        }
        a = cf3Var;
    }
}
