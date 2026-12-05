// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class f19 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ku4(runnable, (byte) 2));
    }
}
