// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pm4 {
    public final sl4 a;
    public final bja b;

    public pm4(sl4 sl4Var, bja bjaVar, tz2 tz2Var, zia ziaVar) {
        sl4Var.getClass();
        bjaVar.getClass();
        tz2Var.getClass();
        ziaVar.getClass();
        this.a = sl4Var;
        this.b = bjaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        sl4Var.a();
        Context applicationContext = sl4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ziaVar);
            x3e.b(vne.a(tz2Var), new om4(this, ziaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
