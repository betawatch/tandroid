// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class tle {
    public static void a(t73 t73Var) {
        if (t73Var != null) {
            try {
                t73Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
