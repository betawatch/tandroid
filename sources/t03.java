// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ u03 b;

    public t03(u03 u03Var, long j) {
        this.b = u03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        y69.i(1, "fatal").putLong("timestamp", this.a);
        ((ach) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
