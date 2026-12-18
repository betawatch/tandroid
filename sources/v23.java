// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v23 {
    public static final e4g c = new e4g(16);
    public final b98 a;
    public final AtomicReference b = new AtomicReference(null);

    public v23(b98 b98Var) {
        this.a = b98Var;
        b98Var.a(new lz2(this, (byte) 1));
    }

    public final e4g a() {
        v23 v23Var = (v23) this.b.get();
        return v23Var == null ? c : v23Var.a();
    }

    public final boolean b() {
        v23 v23Var = (v23) this.b.get();
        return v23Var != null && v23Var.b();
    }

    public final boolean c() {
        v23 v23Var = (v23) this.b.get();
        return v23Var != null && v23Var.c();
    }

    public final void d(String str, long j, ic0 ic0Var) {
        String i = y40.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new mu0((Object) str, j, (Object) ic0Var, (byte) 1));
    }
}
