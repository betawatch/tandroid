// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class cc3 {
    public static final qf3 a;

    static {
        String str;
        qf3 qf3Var;
        int i = ekb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            sd3 sd3Var = br3.a;
            zh5 zh5Var = bn6.a;
            zh5 zh5Var2 = zh5Var.e;
            qf3Var = zh5Var;
            if (zh5Var == null) {
                qf3Var = bc3.w;
            }
        } else {
            qf3Var = bc3.w;
        }
        a = qf3Var;
    }
}
