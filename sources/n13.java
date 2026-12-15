// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        a37.j(1, "fatal").putLong("timestamp", this.a);
        ((xl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
