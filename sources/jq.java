// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, pq pqVar) {
        Objects.requireNonNull(pqVar);
        iq iqVar = new iq(pqVar, (byte) 0);
        wh.a(obj).registerOnBackInvokedCallback(1000000, iqVar);
        return iqVar;
    }

    public static void c(Object obj, Object obj2) {
        wh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
