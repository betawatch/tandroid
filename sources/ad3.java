// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ad3 {
    public static final vf3 a;

    static {
        String str;
        vf3 vf3Var;
        int i = ymb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            pe3 pe3Var = cr3.a;
            fi5 fi5Var = zm6.a;
            fi5 fi5Var2 = fi5Var.e;
            vf3Var = fi5Var;
            if (fi5Var == null) {
                vf3Var = zc3.w;
            }
        } else {
            vf3Var = zc3.w;
        }
        a = vf3Var;
    }
}
