// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class an4 {
    public final dm4 a;
    public final hma b;

    public an4(dm4 dm4Var, hma hmaVar, a03 a03Var, fma fmaVar) {
        dm4Var.getClass();
        hmaVar.getClass();
        a03Var.getClass();
        fmaVar.getClass();
        this.a = dm4Var;
        this.b = hmaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        dm4Var.a();
        Context applicationContext = dm4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(fmaVar);
            y8e.b(use.a(a03Var), new zm4(this, fmaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
