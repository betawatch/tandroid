// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
