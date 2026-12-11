// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a13 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ b13 b;

    public a13(b13 b13Var, long j) {
        this.b = b13Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        xz6.j(1, "fatal").putLong("timestamp", this.a);
        ((cl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
