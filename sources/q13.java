// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class q13 {
    public static final yle c = new yle();
    public final r28 a;
    public final AtomicReference b = new AtomicReference(null);

    public q13(r28 r28Var) {
        this.a = r28Var;
        r28Var.a(new ow2(this, (byte) 2));
    }

    public final yle a() {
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
