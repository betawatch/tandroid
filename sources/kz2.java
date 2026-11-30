// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kz2 {
    public static final jfe c = new jfe();
    public final dx7 a;
    public final AtomicReference b = new AtomicReference(null);

    public kz2(dx7 dx7Var) {
        this.a = dx7Var;
        dx7Var.a(new hu2(this, (byte) 2));
    }

    public final jfe a() {
        kz2 kz2Var = (kz2) this.b.get();
        return kz2Var == null ? c : kz2Var.a();
    }

    public final boolean b() {
        kz2 kz2Var = (kz2) this.b.get();
        return kz2Var != null && kz2Var.b();
    }

    public final boolean c() {
        kz2 kz2Var = (kz2) this.b.get();
        return kz2Var != null && kz2Var.c();
    }

    public final void d(String str, long j, oa0 oa0Var) {
        String i = b00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new ps0((Object) str, j, (Object) oa0Var, (byte) 1));
    }
}
