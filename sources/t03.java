// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class t03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ u03 b;

    public t03(u03 u03Var, long j) {
        this.b = u03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        my6.j(1, "fatal").putLong("timestamp", this.a);
        ((jj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
