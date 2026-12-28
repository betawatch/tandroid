// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jgi {
    public static WeakReference b;
    public final hf4 a;

    public jgi(Context context) {
        this.a = new hf4(context, hvg.a, jp.g, new kl2((byte) 21));
    }

    public static synchronized jgi a(LaunchActivity launchActivity) {
        jgi jgiVar;
        synchronized (jgi.class) {
            WeakReference weakReference = b;
            jgiVar = weakReference == null ? null : (jgi) weakReference.get();
            if (jgiVar == null) {
                jgiVar = new jgi(launchActivity.getApplicationContext());
                b = new WeakReference(jgiVar);
            }
        }
        return jgiVar;
    }
}
