// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
