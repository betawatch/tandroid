// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class rd3 {
    public static final og3 a;

    static {
        String str;
        og3 og3Var;
        int i = ptb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            if3 if3Var = es3.a;
            il5 il5Var = kq6.a;
            il5 il5Var2 = il5Var.e;
            og3Var = il5Var;
            if (il5Var == null) {
                og3Var = qd3.w;
            }
        } else {
            og3Var = qd3.w;
        }
        a = og3Var;
    }
}
