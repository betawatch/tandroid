// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bqh {
    public static WeakReference b;
    public final aj4 a;

    public bqh(Context context) {
        this.a = new aj4(context, a5g.a, wp.g, new ihh((byte) 20));
    }

    public static synchronized bqh a(LaunchActivity launchActivity) {
        bqh bqhVar;
        synchronized (bqh.class) {
            WeakReference weakReference = b;
            bqhVar = weakReference == null ? null : (bqh) weakReference.get();
            if (bqhVar == null) {
                bqhVar = new bqh(launchActivity.getApplicationContext());
                b = new WeakReference(bqhVar);
            }
        }
        return bqhVar;
    }
}
