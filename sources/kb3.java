// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class kb3 {
    public static final ee3 a;

    static {
        String str;
        ee3 ee3Var;
        int i = sjb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            zc3 zc3Var = lp3.a;
            jf5 jf5Var = ek6.a;
            jf5 jf5Var2 = jf5Var.e;
            ee3Var = jf5Var;
            if (jf5Var == null) {
                ee3Var = jb3.w;
            }
        } else {
            ee3Var = jb3.w;
        }
        a = ee3Var;
    }
}
