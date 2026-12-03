// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak {
    public final /* synthetic */ bk a;

    public final void a(ew2 ew2Var) {
        bk bkVar = this.a;
        synchronized (bkVar) {
            ((ArrayList) bkVar.b).add(ew2Var);
            Object obj = bkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
