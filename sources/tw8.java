// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class tw8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new gs4(runnable, (byte) 2));
    }
}
