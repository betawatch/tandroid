// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class m59 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new pv4(runnable, (byte) 2));
    }
}
