// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class nl {
    public final /* synthetic */ ol a;

    public /* synthetic */ nl(ol olVar) {
        this.a = olVar;
    }

    public final void a(es2 es2Var) {
        ol olVar = this.a;
        synchronized (olVar) {
            ((ArrayList) olVar.b).add(es2Var);
            Object obj = olVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
