// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mk {
    public final /* synthetic */ nk a;

    public final void a(yw2 yw2Var) {
        nk nkVar = this.a;
        synchronized (nkVar) {
            ((ArrayList) nkVar.b).add(yw2Var);
            Object obj = nkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
