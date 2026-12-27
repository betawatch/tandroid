// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ll {
    public final /* synthetic */ ml a;

    public /* synthetic */ ll(ml mlVar) {
        this.a = mlVar;
    }

    public final void a(xr2 xr2Var) {
        ml mlVar = this.a;
        synchronized (mlVar) {
            ((ArrayList) mlVar.b).add(xr2Var);
            Object obj = mlVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
