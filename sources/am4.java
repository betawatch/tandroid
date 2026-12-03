// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class am4 {
    public final cl4 a;
    public final oga b;

    public am4(cl4 cl4Var, oga ogaVar, kz2 kz2Var, mga mgaVar) {
        cl4Var.getClass();
        ogaVar.getClass();
        kz2Var.getClass();
        mgaVar.getClass();
        this.a = cl4Var;
        this.b = ogaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        cl4Var.a();
        Context applicationContext = cl4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(mgaVar);
            j1e.b(hle.a(kz2Var), new zl4(this, mgaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
