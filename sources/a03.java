// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        sw6.j(1, "fatal").putLong("timestamp", this.a);
        ((qi5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
