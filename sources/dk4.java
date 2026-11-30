// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dk4 {
    public final gj4 a;
    public final oda b;

    public dk4(gj4 gj4Var, oda odaVar, vx2 vx2Var, mda mdaVar) {
        gj4Var.getClass();
        odaVar.getClass();
        vx2Var.getClass();
        mdaVar.getClass();
        this.a = gj4Var;
        this.b = odaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        gj4Var.a();
        Context applicationContext = gj4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(mdaVar);
            cxd.b(uge.a(vx2Var), new ck4(this, mdaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
