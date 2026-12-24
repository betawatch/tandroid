// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class cc9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new e22(runnable, (byte) 3));
    }
}
