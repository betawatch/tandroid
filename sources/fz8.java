// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new it4(runnable, (byte) 2));
    }
}
