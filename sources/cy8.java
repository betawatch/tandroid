// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class cy8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ls4(runnable, (byte) 2));
    }
}
