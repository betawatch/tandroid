// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class uo {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, ap apVar) {
        Objects.requireNonNull(apVar);
        to toVar = new to(apVar, (byte) 0);
        ag.a(obj).registerOnBackInvokedCallback(1000000, toVar);
        return toVar;
    }

    public static void c(Object obj, Object obj2) {
        ag.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
