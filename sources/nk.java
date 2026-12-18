// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nk {
    public final /* synthetic */ ok a;

    public /* synthetic */ nk(ok okVar) {
        this.a = okVar;
    }

    public final void a(dr2 dr2Var) {
        ok okVar = this.a;
        synchronized (okVar) {
            ((ArrayList) okVar.b).add(dr2Var);
            Object obj = okVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
