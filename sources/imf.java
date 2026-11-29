// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class imf {
    public static WeakReference b;
    public final tb4 a;

    public imf(Context context) {
        this.a = new tb4(context, d1e.a, xo.g, new dmf((byte) 19));
    }

    public static synchronized imf a(LaunchActivity launchActivity) {
        imf imfVar;
        synchronized (imf.class) {
            WeakReference weakReference = b;
            imfVar = weakReference == null ? null : (imf) weakReference.get();
            if (imfVar == null) {
                imfVar = new imf(launchActivity.getApplicationContext());
                b = new WeakReference(imfVar);
            }
        }
        return imfVar;
    }
}
