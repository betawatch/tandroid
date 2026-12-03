// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class u03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ v03 b;

    public u03(v03 v03Var, long j) {
        this.b = v03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        x07.j(1, "fatal").putLong("timestamp", this.a);
        ((lj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
