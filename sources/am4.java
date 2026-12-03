// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
