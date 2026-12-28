// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class d39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new c02(runnable, (byte) 3));
    }
}
