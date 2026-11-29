// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f03 {
    public static final dee c = new dee();
    public final fw7 a;
    public final AtomicReference b = new AtomicReference(null);

    public f03(fw7 fw7Var) {
        this.a = fw7Var;
        fw7Var.a(new uh2(this, (byte) 5));
    }

    public final dee a() {
        f03 f03Var = (f03) this.b.get();
        return f03Var == null ? c : f03Var.a();
    }

    public final boolean b() {
        f03 f03Var = (f03) this.b.get();
        return f03Var != null && f03Var.b();
    }

    public final boolean c() {
        f03 f03Var = (f03) this.b.get();
        return f03Var != null && f03Var.c();
    }

    public final void d(String str, long j, ob0 ob0Var) {
        String i = b10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new qt0((Object) str, j, (Object) ob0Var, (byte) 1));
    }
}
