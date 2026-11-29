// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ d03 b;

    public c03(d03 d03Var, long j) {
        this.b = d03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ow6.j(1, "fatal").putLong("timestamp", this.a);
        ((jh5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
