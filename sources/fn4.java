// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fn4 {
    public final im4 a;
    public final hka b;

    public fn4(im4 im4Var, hka hkaVar, d03 d03Var, fka fkaVar) {
        im4Var.getClass();
        hkaVar.getClass();
        d03Var.getClass();
        fkaVar.getClass();
        this.a = im4Var;
        this.b = hkaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        im4Var.a();
        Context applicationContext = im4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(fkaVar);
            s5e.b(vpe.a(d03Var), new en4(this, fkaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
