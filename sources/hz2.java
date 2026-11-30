// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hz2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ iz2 b;

    public hz2(iz2 iz2Var, long j) {
        this.b = iz2Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        uv6.j(1, "fatal").putLong("timestamp", this.a);
        ((sh5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
