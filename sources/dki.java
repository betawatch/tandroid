// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dki {
    public static WeakReference b;
    public final if4 a;

    public dki(Context context) {
        this.a = new if4(context, czg.a, jp.g, new ll2((byte) 21));
    }

    public static synchronized dki a(LaunchActivity launchActivity) {
        dki dkiVar;
        synchronized (dki.class) {
            WeakReference weakReference = b;
            dkiVar = weakReference == null ? null : (dki) weakReference.get();
            if (dkiVar == null) {
                dkiVar = new dki(launchActivity.getApplicationContext());
                b = new WeakReference(dkiVar);
            }
        }
        return dkiVar;
    }
}
