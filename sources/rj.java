// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class rj {
    public final /* synthetic */ sj a;

    public final void a(kv2 kv2Var) {
        sj sjVar = this.a;
        synchronized (sjVar) {
            ((ArrayList) sjVar.b).add(kv2Var);
            Object obj = sjVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
