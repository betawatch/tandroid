// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        g37.j(1, "fatal").putLong("timestamp", this.a);
        ((cm5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
