// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
