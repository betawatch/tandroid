// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class q13 {
    public static final wle c = new wle();
    public final o28 a;
    public final AtomicReference b = new AtomicReference(null);

    public q13(o28 o28Var) {
        this.a = o28Var;
        o28Var.a(new ow2(this, (byte) 2));
    }

    public final wle a() {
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
