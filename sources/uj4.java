// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uj4 {
    public final xi4 a;
    public final faa b;

    public uj4(xi4 xi4Var, faa faaVar, uw2 uw2Var, daa daaVar) {
        xi4Var.getClass();
        faaVar.getClass();
        uw2Var.getClass();
        daaVar.getClass();
        this.a = xi4Var;
        this.b = faaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        xi4Var.a();
        Context applicationContext = xi4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(daaVar);
            v4h.b(uqh.a(uw2Var), new tj4(this, daaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
