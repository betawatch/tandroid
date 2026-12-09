// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d13 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ e13 b;

    public d13(e13 e13Var, long j) {
        this.b = e13Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        j07.j(1, "fatal").putLong("timestamp", this.a);
        ((dl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
