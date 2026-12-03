// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
