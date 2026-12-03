// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qpf {
    public static WeakReference b;
    public final id4 a;

    public qpf(Context context) {
        this.a = new id4(context, l4e.a, jo.g, new lpf((byte) 19));
    }

    public static synchronized qpf a(LaunchActivity launchActivity) {
        qpf qpfVar;
        synchronized (qpf.class) {
            WeakReference weakReference = b;
            qpfVar = weakReference == null ? null : (qpf) weakReference.get();
            if (qpfVar == null) {
                qpfVar = new qpf(launchActivity.getApplicationContext());
                b = new WeakReference(qpfVar);
            }
        }
        return qpfVar;
    }
}
