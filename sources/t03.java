// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        wx6.j(1, "fatal").putLong("timestamp", this.a);
        ((tj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
