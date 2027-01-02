// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hri {
    public static WeakReference b;
    public final mb4 a;

    public hri(Context context) {
        this.a = new mb4(context, j6h.a, lp.g, new cj2((byte) 21));
    }

    public static synchronized hri a(LaunchActivity launchActivity) {
        hri hriVar;
        synchronized (hri.class) {
            WeakReference weakReference = b;
            hriVar = weakReference == null ? null : (hri) weakReference.get();
            if (hriVar == null) {
                hriVar = new hri(launchActivity.getApplicationContext());
                b = new WeakReference(hriVar);
            }
        }
        return hriVar;
    }
}
