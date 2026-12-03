// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
