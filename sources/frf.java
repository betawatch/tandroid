// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class frf {
    public static WeakReference b;
    public final sd4 a;

    public frf(Context context) {
        this.a = new sd4(context, b6e.a, ko.g, new arf((byte) 19));
    }

    public static synchronized frf a(LaunchActivity launchActivity) {
        frf frfVar;
        synchronized (frf.class) {
            WeakReference weakReference = b;
            frfVar = weakReference == null ? null : (frf) weakReference.get();
            if (frfVar == null) {
                frfVar = new frf(launchActivity.getApplicationContext());
                b = new WeakReference(frfVar);
            }
        }
        return frfVar;
    }
}
