// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gn4 {
    public final jm4 a;
    public final ika b;

    public gn4(jm4 jm4Var, ika ikaVar, d03 d03Var, gka gkaVar) {
        jm4Var.getClass();
        ikaVar.getClass();
        d03Var.getClass();
        gkaVar.getClass();
        this.a = jm4Var;
        this.b = ikaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        jm4Var.a();
        Context applicationContext = jm4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(gkaVar);
            u5e.b(xpe.a(d03Var), new fn4(this, gkaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
