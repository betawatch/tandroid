// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qof {
    public static WeakReference b;
    public final oc4 a;

    public qof(Context context) {
        this.a = new oc4(context, l3e.a, vn.g, new lof((byte) 19));
    }

    public static synchronized qof a(LaunchActivity launchActivity) {
        qof qofVar;
        synchronized (qof.class) {
            WeakReference weakReference = b;
            qofVar = weakReference == null ? null : (qof) weakReference.get();
            if (qofVar == null) {
                qofVar = new qof(launchActivity.getApplicationContext());
                b = new WeakReference(qofVar);
            }
        }
        return qofVar;
    }
}
