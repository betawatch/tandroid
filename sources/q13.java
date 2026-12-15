// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q13 {
    public static final ule c = new ule();
    public final n28 a;
    public final AtomicReference b = new AtomicReference(null);

    public q13(n28 n28Var) {
        this.a = n28Var;
        n28Var.a(new ow2(this, (byte) 2));
    }

    public final ule a() {
        q13 q13Var = (q13) this.b.get();
        return q13Var == null ? c : q13Var.a();
    }

    public final boolean b() {
        q13 q13Var = (q13) this.b.get();
        return q13Var != null && q13Var.b();
    }

    public final boolean c() {
        q13 q13Var = (q13) this.b.get();
        return q13Var != null && q13Var.c();
    }

    public final void d(String str, long j, xb0 xb0Var) {
        String j2 = o40.j("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", j2, null);
        }
        this.a.a(new yt0((Object) str, j, (Object) xb0Var, (byte) 1));
    }
}
