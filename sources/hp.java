// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
