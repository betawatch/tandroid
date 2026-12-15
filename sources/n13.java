// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        e37.j(1, "fatal").putLong("timestamp", this.a);
        ((am5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
