// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class np {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, tp tpVar) {
        Objects.requireNonNull(tpVar);
        mp mpVar = new mp(tpVar, (byte) 0);
        pg.a(obj).registerOnBackInvokedCallback(1000000, mpVar);
        return mpVar;
    }

    public static void c(Object obj, Object obj2) {
        pg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
