// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class hq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, nq nqVar) {
        Objects.requireNonNull(nqVar);
        gq gqVar = new gq(nqVar, (byte) 0);
        sh.a(obj).registerOnBackInvokedCallback(1000000, gqVar);
        return gqVar;
    }

    public static void c(Object obj, Object obj2) {
        sh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
