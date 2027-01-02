// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ey2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ fy2 b;

    public ey2(fy2 fy2Var, long j) {
        this.b = fy2Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        s98.h(1, "fatal").putLong("timestamp", this.a);
        ((qii) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
