// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fl4 {
    public final ik4 a;
    public final zfa b;

    public fl4(ik4 ik4Var, zfa zfaVar, qy2 qy2Var, xfa xfaVar) {
        ik4Var.getClass();
        zfaVar.getClass();
        qy2Var.getClass();
        xfaVar.getClass();
        this.a = ik4Var;
        this.b = zfaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        ik4Var.a();
        Context applicationContext = ik4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(xfaVar);
            k0e.b(jke.a(qy2Var), new el4(this, xfaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
