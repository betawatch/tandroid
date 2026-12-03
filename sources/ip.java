// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ip {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, op opVar) {
        Objects.requireNonNull(opVar);
        hp hpVar = new hp(opVar, (byte) 0);
        jg.a(obj).registerOnBackInvokedCallback(1000000, hpVar);
        return hpVar;
    }

    public static void c(Object obj, Object obj2) {
        jg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
