// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak {
    public final /* synthetic */ bk a;

    public final void a(dw2 dw2Var) {
        bk bkVar = this.a;
        synchronized (bkVar) {
            ((ArrayList) bkVar.b).add(dw2Var);
            Object obj = bkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
