// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nl {
    public final /* synthetic */ ol a;

    public /* synthetic */ nl(ol olVar) {
        this.a = olVar;
    }

    public final void a(gs2 gs2Var) {
        ol olVar = this.a;
        synchronized (olVar) {
            ((ArrayList) olVar.b).add(gs2Var);
            Object obj = olVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
