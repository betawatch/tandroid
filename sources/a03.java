// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
