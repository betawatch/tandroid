// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class db9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new c22(runnable, (byte) 3));
    }
}
