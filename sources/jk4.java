// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jk4 {
    public final mj4 a;
    public final uea b;

    public jk4(mj4 mj4Var, uea ueaVar, xx2 xx2Var, sea seaVar) {
        mj4Var.getClass();
        ueaVar.getClass();
        xx2Var.getClass();
        seaVar.getClass();
        this.a = mj4Var;
        this.b = ueaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        mj4Var.a();
        Context applicationContext = mj4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(seaVar);
            czd.b(yie.a(xx2Var), new ik4(this, seaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
