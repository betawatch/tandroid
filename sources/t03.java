// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        ny6.j(1, "fatal").putLong("timestamp", this.a);
        ((kj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
