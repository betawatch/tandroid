// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class q13 {
    public static final kle c = new kle();
    public final j28 a;
    public final AtomicReference b = new AtomicReference(null);

    public q13(j28 j28Var) {
        this.a = j28Var;
        j28Var.a(new ow2(this, (byte) 2));
    }

    public final kle a() {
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
