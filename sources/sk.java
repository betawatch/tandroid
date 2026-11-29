// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class sk {
    public final /* synthetic */ tk a;

    public final void a(mv2 mv2Var) {
        tk tkVar = this.a;
        synchronized (tkVar) {
            ((ArrayList) tkVar.b).add(mv2Var);
            Object obj = tkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
