// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class esf {
    public static WeakReference b;
    public final ae4 a;

    public esf(Context context) {
        this.a = new ae4(context, z6e.a, wo.g, new zrf((byte) 19));
    }

    public static synchronized esf a(LaunchActivity launchActivity) {
        esf esfVar;
        synchronized (esf.class) {
            WeakReference weakReference = b;
            esfVar = weakReference == null ? null : (esf) weakReference.get();
            if (esfVar == null) {
                esfVar = new esf(launchActivity.getApplicationContext());
                b = new WeakReference(esfVar);
            }
        }
        return esfVar;
    }
}
