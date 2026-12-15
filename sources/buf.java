// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class buf {
    public static WeakReference b;
    public final qe4 a;

    public buf(Context context) {
        this.a = new qe4(context, w8e.a, xo.g, new wtf((byte) 19));
    }

    public static synchronized buf a(LaunchActivity launchActivity) {
        buf bufVar;
        synchronized (buf.class) {
            WeakReference weakReference = b;
            bufVar = weakReference == null ? null : (buf) weakReference.get();
            if (bufVar == null) {
                bufVar = new buf(launchActivity.getApplicationContext());
                b = new WeakReference(bufVar);
            }
        }
        return bufVar;
    }
}
