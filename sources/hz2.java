// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hz2 {
    public static final yj2 c = new yj2(17);
    public final c08 a;
    public final AtomicReference b = new AtomicReference(null);

    public hz2(c08 c08Var) {
        this.a = c08Var;
        c08Var.a(new mm2(this, (byte) 4));
    }

    public final yj2 a() {
        hz2 hz2Var = (hz2) this.b.get();
        return hz2Var == null ? c : hz2Var.a();
    }

    public final boolean b() {
        hz2 hz2Var = (hz2) this.b.get();
        return hz2Var != null && hz2Var.b();
    }

    public final boolean c() {
        hz2 hz2Var = (hz2) this.b.get();
        return hz2Var != null && hz2Var.c();
    }

    public final void d(String str, long j, lc0 lc0Var) {
        String i = c50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new wt0((Object) str, j, (Object) lc0Var, (byte) 1));
    }
}
