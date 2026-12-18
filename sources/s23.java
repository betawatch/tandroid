// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s23 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ t23 b;

    public s23(t23 t23Var, long j) {
        this.b = t23Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        le9.j(1, "fatal").putLong("timestamp", this.a);
        ((en2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
