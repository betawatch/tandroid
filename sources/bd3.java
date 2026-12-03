// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
