// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class m29 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ru4(runnable, (byte) 2));
    }
}
