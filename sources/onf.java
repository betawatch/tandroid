// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class onf {
    public static WeakReference b;
    public final sb4 a;

    public onf(Context context) {
        this.a = new sb4(context, j2e.a, wn.g, new jnf((byte) 19));
    }

    public static synchronized onf a(LaunchActivity launchActivity) {
        onf onfVar;
        synchronized (onf.class) {
            WeakReference weakReference = b;
            onfVar = weakReference == null ? null : (onf) weakReference.get();
            if (onfVar == null) {
                onfVar = new onf(launchActivity.getApplicationContext());
                b = new WeakReference(onfVar);
            }
        }
        return onfVar;
    }
}
