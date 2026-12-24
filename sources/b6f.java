// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class b6f {
    public static void a(mc3 mc3Var) {
        if (mc3Var != null) {
            try {
                mc3Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
