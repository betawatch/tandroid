// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class es4 {
    public final hr4 a;
    public final yta b;

    public es4(hr4 hr4Var, yta ytaVar, k23 k23Var, wta wtaVar) {
        hr4Var.getClass();
        ytaVar.getClass();
        k23Var.getClass();
        wtaVar.getClass();
        this.a = hr4Var;
        this.b = ytaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        hr4Var.a();
        Context applicationContext = hr4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(wtaVar);
            bje.b(v3f.a(k23Var), new ds4(this, wtaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
