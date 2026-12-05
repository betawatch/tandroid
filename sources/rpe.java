// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class rpe {
    public static void a(g93 g93Var) {
        if (g93Var != null) {
            try {
                g93Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
