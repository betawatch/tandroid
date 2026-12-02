// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
