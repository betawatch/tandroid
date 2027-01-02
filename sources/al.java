// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class al {
    public final /* synthetic */ bl a;

    public /* synthetic */ al(bl blVar) {
        this.a = blVar;
    }

    public final void a(an2 an2Var) {
        bl blVar = this.a;
        synchronized (blVar) {
            ((ArrayList) blVar.b).add(an2Var);
            Object obj = blVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
