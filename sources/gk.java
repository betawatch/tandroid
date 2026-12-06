// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gk {
    public final /* synthetic */ hk a;

    public final void a(iw2 iw2Var) {
        hk hkVar = this.a;
        synchronized (hkVar) {
            ((ArrayList) hkVar.b).add(iw2Var);
            Object obj = hkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
