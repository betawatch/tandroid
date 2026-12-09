// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mk {
    public final /* synthetic */ nk a;

    public final void a(nw2 nw2Var) {
        nk nkVar = this.a;
        synchronized (nkVar) {
            ((ArrayList) nkVar.b).add(nw2Var);
            Object obj = nkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
