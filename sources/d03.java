// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class d03 {
    public static final nge c = new nge();
    public final iy7 a;
    public final AtomicReference b = new AtomicReference(null);

    public d03(iy7 iy7Var) {
        this.a = iy7Var;
        iy7Var.a(new ku2(this, (byte) 3));
    }

    public final nge a() {
        d03 d03Var = (d03) this.b.get();
        return d03Var == null ? c : d03Var.a();
    }

    public final boolean b() {
        d03 d03Var = (d03) this.b.get();
        return d03Var != null && d03Var.b();
    }

    public final boolean c() {
        d03 d03Var = (d03) this.b.get();
        return d03Var != null && d03Var.c();
    }

    public final void d(String str, long j, ya0 ya0Var) {
        String i = m00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new bt0((Object) str, j, (Object) ya0Var, (byte) 1));
    }
}
