// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g13 {
    public static final yje c = new yje();
    public final s18 a;
    public final AtomicReference b = new AtomicReference(null);

    public g13(s18 s18Var) {
        this.a = s18Var;
        s18Var.a(new nv2(this, (byte) 3));
    }

    public final yje a() {
        g13 g13Var = (g13) this.b.get();
        return g13Var == null ? c : g13Var.a();
    }

    public final boolean b() {
        g13 g13Var = (g13) this.b.get();
        return g13Var != null && g13Var.b();
    }

    public final boolean c() {
        g13 g13Var = (g13) this.b.get();
        return g13Var != null && g13Var.c();
    }

    public final void d(String str, long j, wb0 wb0Var) {
        String i = k10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new yt0((Object) str, j, (Object) wb0Var, (byte) 1));
    }
}
