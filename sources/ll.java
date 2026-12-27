// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ll {
    public final /* synthetic */ ml a;

    public /* synthetic */ ll(ml mlVar) {
        this.a = mlVar;
    }

    public final void a(yr2 yr2Var) {
        ml mlVar = this.a;
        synchronized (mlVar) {
            ((ArrayList) mlVar.b).add(yr2Var);
            Object obj = mlVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
