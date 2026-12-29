// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
