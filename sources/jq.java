// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, pq pqVar) {
        Objects.requireNonNull(pqVar);
        iq iqVar = new iq(pqVar, (byte) 0);
        uh.a(obj).registerOnBackInvokedCallback(1000000, iqVar);
        return iqVar;
    }

    public static void c(Object obj, Object obj2) {
        uh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
