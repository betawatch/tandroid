// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p33 {
    public static final hoh c = new hoh(16);
    public final o98 a;
    public final AtomicReference b = new AtomicReference(null);

    public p33(o98 o98Var) {
        this.a = o98Var;
        o98Var.a(new nq2(this, (byte) 4));
    }

    public final hoh a() {
        p33 p33Var = (p33) this.b.get();
        return p33Var == null ? c : p33Var.a();
    }

    public final boolean b() {
        p33 p33Var = (p33) this.b.get();
        return p33Var != null && p33Var.b();
    }

    public final boolean c() {
        p33 p33Var = (p33) this.b.get();
        return p33Var != null && p33Var.c();
    }

    public final void d(String str, long j, gd0 gd0Var) {
        String i = w50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new hv0((Object) str, j, (Object) gd0Var, (byte) 1));
    }
}
