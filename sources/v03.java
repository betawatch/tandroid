// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v03 {
    public static final kl2 c = new kl2(17);
    public final v28 a;
    public final AtomicReference b = new AtomicReference(null);

    public v03(v28 v28Var) {
        this.a = v28Var;
        v28Var.a(new zn2(this, (byte) 4));
    }

    public final kl2 a() {
        v03 v03Var = (v03) this.b.get();
        return v03Var == null ? c : v03Var.a();
    }

    public final boolean b() {
        v03 v03Var = (v03) this.b.get();
        return v03Var != null && v03Var.b();
    }

    public final boolean c() {
        v03 v03Var = (v03) this.b.get();
        return v03Var != null && v03Var.c();
    }

    public final void d(String str, long j, qc0 qc0Var) {
        String i = h50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new hu0((Object) str, j, (Object) qc0Var, (byte) 1));
    }
}
