// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b13 {
    public static final fje c = new fje();
    public final n08 a;
    public final AtomicReference b = new AtomicReference(null);

    public b13(n08 n08Var) {
        this.a = n08Var;
        n08Var.a(new yv2(this, (byte) 2));
    }

    public final fje a() {
        b13 b13Var = (b13) this.b.get();
        return b13Var == null ? c : b13Var.a();
    }

    public final boolean b() {
        b13 b13Var = (b13) this.b.get();
        return b13Var != null && b13Var.b();
    }

    public final boolean c() {
        b13 b13Var = (b13) this.b.get();
        return b13Var != null && b13Var.c();
    }

    public final void d(String str, long j, rb0 rb0Var) {
        String i = f10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new tt0((Object) str, j, (Object) rb0Var, (byte) 1));
    }
}
