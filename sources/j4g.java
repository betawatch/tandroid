// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j4g {
    public static WeakReference b;
    public final di4 a;

    public j4g(Context context) {
        this.a = new di4(context, eje.a, yo.g, new pvf((byte) 20));
    }

    public static synchronized j4g a(LaunchActivity launchActivity) {
        j4g j4gVar;
        synchronized (j4g.class) {
            WeakReference weakReference = b;
            j4gVar = weakReference == null ? null : (j4g) weakReference.get();
            if (j4gVar == null) {
                j4gVar = new j4g(launchActivity.getApplicationContext());
                b = new WeakReference(j4gVar);
            }
        }
        return j4gVar;
    }
}
