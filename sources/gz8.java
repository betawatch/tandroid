// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class gz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ht4(runnable, (byte) 2));
    }
}
