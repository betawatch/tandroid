// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class v39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new kv4(runnable, (byte) 2));
    }
}
