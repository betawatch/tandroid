// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lk {
    public final /* synthetic */ mk a;

    public final void a(lw2 lw2Var) {
        mk mkVar = this.a;
        synchronized (mkVar) {
            ((ArrayList) mkVar.b).add(lw2Var);
            Object obj = mkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
