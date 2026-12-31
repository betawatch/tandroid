// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ez2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ fz2 b;

    public ez2(fz2 fz2Var, long j) {
        this.b = fz2Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        dd8.h(1, "fatal").putLong("timestamp", this.a);
        ((wii) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
