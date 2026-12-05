// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jm4 {
    public final ml4 a;
    public final vha b;

    public jm4(ml4 ml4Var, vha vhaVar, jz2 jz2Var, tha thaVar) {
        ml4Var.getClass();
        vhaVar.getClass();
        jz2Var.getClass();
        thaVar.getClass();
        this.a = ml4Var;
        this.b = vhaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        ml4Var.a();
        Context applicationContext = ml4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(thaVar);
            z2e.b(wme.a(jz2Var), new im4(this, thaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
