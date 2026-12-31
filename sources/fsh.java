// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fsh {
    public static void a(t73 t73Var) {
        if (t73Var != null) {
            try {
                t73Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
