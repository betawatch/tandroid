// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gz2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ hz2 b;

    public gz2(hz2 hz2Var, long j) {
        this.b = hz2Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        uv6.j(1, "fatal").putLong("timestamp", this.a);
        ((og5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
