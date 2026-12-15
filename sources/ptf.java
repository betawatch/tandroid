// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ptf {
    public static WeakReference b;
    public final ne4 a;

    public ptf(Context context) {
        this.a = new ne4(context, k8e.a, xo.g, new ktf((byte) 19));
    }

    public static synchronized ptf a(LaunchActivity launchActivity) {
        ptf ptfVar;
        synchronized (ptf.class) {
            WeakReference weakReference = b;
            ptfVar = weakReference == null ? null : (ptf) weakReference.get();
            if (ptfVar == null) {
                ptfVar = new ptf(launchActivity.getApplicationContext());
                b = new WeakReference(ptfVar);
            }
        }
        return ptfVar;
    }
}
