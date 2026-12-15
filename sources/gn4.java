// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gn4 {
    public final jm4 a;
    public final kka b;

    public gn4(jm4 jm4Var, kka kkaVar, d03 d03Var, ika ikaVar) {
        jm4Var.getClass();
        kkaVar.getClass();
        d03Var.getClass();
        ikaVar.getClass();
        this.a = jm4Var;
        this.b = kkaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        jm4Var.a();
        Context applicationContext = jm4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ikaVar);
            w5e.b(zpe.a(d03Var), new fn4(this, ikaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
