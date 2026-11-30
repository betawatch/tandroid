// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class nb3 {
    public static final he3 a;

    static {
        String str;
        he3 he3Var;
        int i = zkb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            cd3 cd3Var = op3.a;
            ng5 ng5Var = il6.a;
            ng5 ng5Var2 = ng5Var.e;
            he3Var = ng5Var;
            if (ng5Var == null) {
                he3Var = mb3.w;
            }
        } else {
            he3Var = mb3.w;
        }
        a = he3Var;
    }
}
