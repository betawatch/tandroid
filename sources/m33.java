// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ n33 b;

    public m33(n33 n33Var, long j) {
        this.b = n33Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        de9.i(1, "fatal").putLong("timestamp", this.a);
        ((zn2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
