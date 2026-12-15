// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dn4 {
    public final gm4 a;
    public final eka b;

    public dn4(gm4 gm4Var, eka ekaVar, d03 d03Var, cka ckaVar) {
        gm4Var.getClass();
        ekaVar.getClass();
        d03Var.getClass();
        ckaVar.getClass();
        this.a = gm4Var;
        this.b = ekaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        gm4Var.a();
        Context applicationContext = gm4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ckaVar);
            i5e.b(lpe.a(d03Var), new cn4(this, ckaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
