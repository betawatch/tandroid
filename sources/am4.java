// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class am4 {
    public final cl4 a;
    public final oga b;

    public am4(cl4 cl4Var, oga ogaVar, jz2 jz2Var, mga mgaVar) {
        cl4Var.getClass();
        ogaVar.getClass();
        jz2Var.getClass();
        mgaVar.getClass();
        this.a = cl4Var;
        this.b = ogaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        cl4Var.a();
        Context applicationContext = cl4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(mgaVar);
            k1e.b(ile.a(jz2Var), new zl4(this, mgaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
