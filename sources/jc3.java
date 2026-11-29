// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class jc3 {
    public static final ff3 a;

    static {
        String str;
        ff3 ff3Var;
        int i = ckb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            yd3 yd3Var = iq3.a;
            eg5 eg5Var = zk6.a;
            eg5 eg5Var2 = eg5Var.e;
            ff3Var = eg5Var;
            if (eg5Var == null) {
                ff3Var = ic3.w;
            }
        } else {
            ff3Var = ic3.w;
        }
        a = ff3Var;
    }
}
