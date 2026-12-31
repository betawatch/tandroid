// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class al {
    public final /* synthetic */ bl a;

    public /* synthetic */ al(bl blVar) {
        this.a = blVar;
    }

    public final void a(wn2 wn2Var) {
        bl blVar = this.a;
        synchronized (blVar) {
            ((ArrayList) blVar.b).add(wn2Var);
            Object obj = blVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
