// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class duf {
    public static WeakReference b;
    public final qe4 a;

    public duf(Context context) {
        this.a = new qe4(context, y8e.a, xo.g, new ytf((byte) 19));
    }

    public static synchronized duf a(LaunchActivity launchActivity) {
        duf dufVar;
        synchronized (duf.class) {
            WeakReference weakReference = b;
            dufVar = weakReference == null ? null : (duf) weakReference.get();
            if (dufVar == null) {
                dufVar = new duf(launchActivity.getApplicationContext());
                b = new WeakReference(dufVar);
            }
        }
        return dufVar;
    }
}
