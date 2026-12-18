// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class na9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new g12(runnable, (byte) 3));
    }
}
