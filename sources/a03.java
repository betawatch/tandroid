// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class a03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ b03 b;

    public a03(b03 b03Var, long j) {
        this.b = b03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        rw6.j(1, "fatal").putLong("timestamp", this.a);
        ((pi5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
