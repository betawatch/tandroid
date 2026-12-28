// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ s03 b;

    public r03(s03 s03Var, long j) {
        this.b = s03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        g59.i(1, "fatal").putLong("timestamp", this.a);
        ((g8h) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
