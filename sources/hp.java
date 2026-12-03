// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class hp {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, np npVar) {
        Objects.requireNonNull(npVar);
        gp gpVar = new gp(npVar, (byte) 0);
        ig.a(obj).registerOnBackInvokedCallback(1000000, gpVar);
        return gpVar;
    }

    public static void c(Object obj, Object obj2) {
        ig.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
