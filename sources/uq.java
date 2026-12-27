// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class uq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, ar arVar) {
        Objects.requireNonNull(arVar);
        tq tqVar = new tq(arVar, (byte) 0);
        vh.a(obj).registerOnBackInvokedCallback(1000000, tqVar);
        return tqVar;
    }

    public static void c(Object obj, Object obj2) {
        vh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
