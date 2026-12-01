// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class gz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ht4(runnable, (byte) 2));
    }
}
