// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class t39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new iv4(runnable, (byte) 2));
    }
}
