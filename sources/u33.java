// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ v33 b;

    public u33(v33 v33Var, long j) {
        this.b = v33Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        dg9.i(1, "fatal").putLong("timestamp", this.a);
        ((ho2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
