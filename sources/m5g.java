// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m5g {
    public static WeakReference b;
    public final fj4 a;

    public m5g(Context context) {
        this.a = new fj4(context, lke.a, yp.g, new twf((byte) 20));
    }

    public static synchronized m5g a(LaunchActivity launchActivity) {
        m5g m5gVar;
        synchronized (m5g.class) {
            WeakReference weakReference = b;
            m5gVar = weakReference == null ? null : (m5g) weakReference.get();
            if (m5gVar == null) {
                m5gVar = new m5g(launchActivity.getApplicationContext());
                b = new WeakReference(m5gVar);
            }
        }
        return m5gVar;
    }
}
