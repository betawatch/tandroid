// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class o3f {
    public static void a(ib3 ib3Var) {
        if (ib3Var != null) {
            try {
                ib3Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
