// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rf3 {
    public static final fj3 a;

    static {
        String str;
        fj3 fj3Var;
        int i = lzb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            ih3 ih3Var = qu3.a;
            pp5 pp5Var = cv6.a;
            pp5 pp5Var2 = pp5Var.e;
            fj3Var = pp5Var;
            if (pp5Var == null) {
                fj3Var = qf3.w;
            }
        } else {
            fj3Var = qf3.w;
        }
        a = fj3Var;
    }
}
