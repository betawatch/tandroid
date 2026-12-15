// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n13 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ o13 b;

    public n13(o13 o13Var, long j) {
        this.b = o13Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        d37.j(1, "fatal").putLong("timestamp", this.a);
        ((zl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
