// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lxf {
    public static WeakReference b;
    public final ne4 a;

    public lxf(Context context) {
        this.a = new ne4(context, gce.a, xo.g, new gxf((byte) 19));
    }

    public static synchronized lxf a(LaunchActivity launchActivity) {
        lxf lxfVar;
        synchronized (lxf.class) {
            WeakReference weakReference = b;
            lxfVar = weakReference == null ? null : (lxf) weakReference.get();
            if (lxfVar == null) {
                lxfVar = new lxf(launchActivity.getApplicationContext());
                b = new WeakReference(lxfVar);
            }
        }
        return lxfVar;
    }
}
