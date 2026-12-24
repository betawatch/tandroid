// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o13 {
    public static final gpe c = new gpe();
    public final d48 a;
    public final AtomicReference b = new AtomicReference(null);

    public o13(d48 d48Var) {
        this.a = d48Var;
        d48Var.a(new uv2(this, (byte) 3));
    }

    public final gpe a() {
        o13 o13Var = (o13) this.b.get();
        return o13Var == null ? c : o13Var.a();
    }

    public final boolean b() {
        o13 o13Var = (o13) this.b.get();
        return o13Var != null && o13Var.b();
    }

    public final boolean c() {
        o13 o13Var = (o13) this.b.get();
        return o13Var != null && o13Var.c();
    }

    public final void d(String str, long j, xb0 xb0Var) {
        String j2 = o40.j("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", j2, null);
        }
        this.a.a(new ut0((Object) str, j, (Object) xb0Var, (byte) 1));
    }
}
