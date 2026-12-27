// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ur4 {
    public final xq4 a;
    public final rsa b;

    public ur4(xq4 xq4Var, rsa rsaVar, b23 b23Var, psa psaVar) {
        xq4Var.getClass();
        rsaVar.getClass();
        b23Var.getClass();
        psaVar.getClass();
        this.a = xq4Var;
        this.b = rsaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        xq4Var.a();
        Context applicationContext = xq4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(psaVar);
            z0g.b(amg.a(b23Var), new tr4(this, psaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
