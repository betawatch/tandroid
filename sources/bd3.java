// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class bd3 {
    public static final wf3 a;

    static {
        String str;
        wf3 wf3Var;
        int i = ymb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            qe3 qe3Var = dr3.a;
            gi5 gi5Var = an6.a;
            gi5 gi5Var2 = gi5Var.e;
            wf3Var = gi5Var;
            if (gi5Var == null) {
                wf3Var = ad3.w;
            }
        } else {
            wf3Var = ad3.w;
        }
        a = wf3Var;
    }
}
