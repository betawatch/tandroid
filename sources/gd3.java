// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class gd3 {
    public static final bg3 a;

    static {
        String str;
        bg3 bg3Var;
        int i = tob.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            ve3 ve3Var = ir3.a;
            ui5 ui5Var = qn6.a;
            ui5 ui5Var2 = ui5Var.e;
            bg3Var = ui5Var;
            if (ui5Var == null) {
                bg3Var = fd3.w;
            }
        } else {
            bg3Var = fd3.w;
        }
        a = bg3Var;
    }
}
