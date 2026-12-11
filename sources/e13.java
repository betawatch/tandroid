// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e13 {
    public static final rje c = new rje();
    public final h18 a;
    public final AtomicReference b = new AtomicReference(null);

    public e13(h18 h18Var) {
        this.a = h18Var;
        h18Var.a(new lv2(this, (byte) 3));
    }

    public final rje a() {
        e13 e13Var = (e13) this.b.get();
        return e13Var == null ? c : e13Var.a();
    }

    public final boolean b() {
        e13 e13Var = (e13) this.b.get();
        return e13Var != null && e13Var.b();
    }

    public final boolean c() {
        e13 e13Var = (e13) this.b.get();
        return e13Var != null && e13Var.c();
    }

    public final void d(String str, long j, wb0 wb0Var) {
        String i = j10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new yt0((Object) str, j, (Object) wb0Var, (byte) 1));
    }
}
