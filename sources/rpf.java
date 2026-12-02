// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rpf {
    public static WeakReference b;
    public final jd4 a;

    public rpf(Context context) {
        this.a = new jd4(context, m4e.a, jo.g, new mpf((byte) 19));
    }

    public static synchronized rpf a(LaunchActivity launchActivity) {
        rpf rpfVar;
        synchronized (rpf.class) {
            WeakReference weakReference = b;
            rpfVar = weakReference == null ? null : (rpf) weakReference.get();
            if (rpfVar == null) {
                rpfVar = new rpf(launchActivity.getApplicationContext());
                b = new WeakReference(rpfVar);
            }
        }
        return rpfVar;
    }
}
