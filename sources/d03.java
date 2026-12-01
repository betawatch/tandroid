// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d03 {
    public static final mge c = new mge();
    public final hy7 a;
    public final AtomicReference b = new AtomicReference(null);

    public d03(hy7 hy7Var) {
        this.a = hy7Var;
        hy7Var.a(new ku2(this, (byte) 3));
    }

    public final mge a() {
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
