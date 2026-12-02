// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
