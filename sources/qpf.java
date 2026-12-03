// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qpf {
    public static WeakReference b;
    public final jd4 a;

    public qpf(Context context) {
        this.a = new jd4(context, l4e.a, ko.g, new lpf((byte) 19));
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
