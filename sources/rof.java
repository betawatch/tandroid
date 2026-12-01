// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
