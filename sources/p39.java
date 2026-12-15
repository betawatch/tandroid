// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class p39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new fv4(runnable, (byte) 2));
    }
}
