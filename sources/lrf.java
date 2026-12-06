// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lrf {
    public static WeakReference b;
    public final wd4 a;

    public lrf(Context context) {
        this.a = new wd4(context, g6e.a, po.g, new grf((byte) 19));
    }

    public static synchronized lrf a(LaunchActivity launchActivity) {
        lrf lrfVar;
        synchronized (lrf.class) {
            WeakReference weakReference = b;
            lrfVar = weakReference == null ? null : (lrf) weakReference.get();
            if (lrfVar == null) {
                lrfVar = new lrf(launchActivity.getApplicationContext());
                b = new WeakReference(lrfVar);
            }
        }
        return lrfVar;
    }
}
