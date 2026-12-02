// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class rof {
    public static WeakReference b;
    public final nc4 a;

    public rof(Context context) {
        this.a = new nc4(context, m3e.a, vn.g, new mof((byte) 19));
    }

    public static synchronized rof a(LaunchActivity launchActivity) {
        rof rofVar;
        synchronized (rof.class) {
            WeakReference weakReference = b;
            rofVar = weakReference == null ? null : (rof) weakReference.get();
            if (rofVar == null) {
                rofVar = new rof(launchActivity.getApplicationContext());
                b = new WeakReference(rofVar);
            }
        }
        return rofVar;
    }
}
