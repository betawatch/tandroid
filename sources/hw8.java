// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hw8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new my1(runnable, (byte) 3));
    }
}
