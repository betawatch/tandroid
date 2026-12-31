// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ori {
    public static WeakReference b;
    public final fd4 a;

    public ori(Context context) {
        this.a = new fd4(context, q6h.a, lp.g, new yj2((byte) 21));
    }

    public static synchronized ori a(LaunchActivity launchActivity) {
        ori oriVar;
        synchronized (ori.class) {
            WeakReference weakReference = b;
            oriVar = weakReference == null ? null : (ori) weakReference.get();
            if (oriVar == null) {
                oriVar = new ori(launchActivity.getApplicationContext());
                b = new WeakReference(oriVar);
            }
        }
        return oriVar;
    }
}
