// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cs4 {
    public final fr4 a;
    public final ysa b;

    public cs4(fr4 fr4Var, ysa ysaVar, i23 i23Var, wsa wsaVar) {
        fr4Var.getClass();
        ysaVar.getClass();
        i23Var.getClass();
        wsaVar.getClass();
        this.a = fr4Var;
        this.b = ysaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        fr4Var.a();
        Context applicationContext = fr4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(wsaVar);
            the.b(q2f.a(i23Var), new bs4(this, wsaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
