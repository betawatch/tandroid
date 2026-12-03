// default package

import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class coe {
    public static void a(g93 g93Var) {
        if (g93Var != null) {
            try {
                g93Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
