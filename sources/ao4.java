// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ao4 {
    public final dn4 a;
    public final hja b;

    public ao4(dn4 dn4Var, hja hjaVar, hz2 hz2Var, fja fjaVar) {
        dn4Var.getClass();
        hjaVar.getClass();
        hz2Var.getClass();
        fjaVar.getClass();
        this.a = dn4Var;
        this.b = hjaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        dn4Var.a();
        Context applicationContext = dn4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(fjaVar);
            atg.b(bfh.a(hz2Var), new zn4(this, fjaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
