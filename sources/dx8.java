// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class dx8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ls4(runnable, (byte) 2));
    }
}
