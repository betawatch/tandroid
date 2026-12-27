// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class moh {
    public static WeakReference b;
    public final zi4 a;

    public moh(Context context) {
        this.a = new zi4(context, l3g.a, wp.g, new tfh((byte) 20));
    }

    public static synchronized moh a(LaunchActivity launchActivity) {
        moh mohVar;
        synchronized (moh.class) {
            WeakReference weakReference = b;
            mohVar = weakReference == null ? null : (moh) weakReference.get();
            if (mohVar == null) {
                mohVar = new moh(launchActivity.getApplicationContext());
                b = new WeakReference(mohVar);
            }
        }
        return mohVar;
    }
}
