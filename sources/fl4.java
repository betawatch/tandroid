// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fl4 {
    public final ik4 a;
    public final yfa b;

    public fl4(ik4 ik4Var, yfa yfaVar, qy2 qy2Var, wfa wfaVar) {
        ik4Var.getClass();
        yfaVar.getClass();
        qy2Var.getClass();
        wfaVar.getClass();
        this.a = ik4Var;
        this.b = yfaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        ik4Var.a();
        Context applicationContext = ik4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(wfaVar);
            j0e.b(ike.a(qy2Var), new el4(this, wfaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
