// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
