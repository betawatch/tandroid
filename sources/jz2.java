// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jz2 {
    public static final pde c = new pde();
    public final wv7 a;
    public final AtomicReference b = new AtomicReference(null);

    public jz2(wv7 wv7Var) {
        this.a = wv7Var;
        wv7Var.a(new qt2(this, (byte) 3));
    }

    public final pde a() {
        jz2 jz2Var = (jz2) this.b.get();
        return jz2Var == null ? c : jz2Var.a();
    }

    public final boolean b() {
        jz2 jz2Var = (jz2) this.b.get();
        return jz2Var != null && jz2Var.b();
    }

    public final boolean c() {
        jz2 jz2Var = (jz2) this.b.get();
        return jz2Var != null && jz2Var.c();
    }

    public final void d(String str, long j, oa0 oa0Var) {
        String i = b00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new ps0((Object) str, j, (Object) oa0Var, (byte) 1));
    }
}
