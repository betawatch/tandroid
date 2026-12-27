// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ m33 b;

    public l33(m33 m33Var, long j) {
        this.b = m33Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        dd9.i(1, "fatal").putLong("timestamp", this.a);
        ((yn2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
