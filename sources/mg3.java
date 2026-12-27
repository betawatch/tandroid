// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class mg3 {
    public static final ak3 a;

    static {
        String str;
        ak3 ak3Var;
        int i = zzb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            ci3 ci3Var = qv3.a;
            lq5 lq5Var = dw6.a;
            lq5 lq5Var2 = lq5Var.e;
            ak3Var = lq5Var;
            if (lq5Var == null) {
                ak3Var = lg3.w;
            }
        } else {
            ak3Var = lg3.w;
        }
        a = ak3Var;
    }
}
