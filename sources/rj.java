// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
