// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class o19 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ou4(runnable, (byte) 2));
    }
}
