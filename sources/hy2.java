// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hy2 {
    public static final cj2 c = new cj2(17);
    public final mx7 a;
    public final AtomicReference b = new AtomicReference(null);

    public hy2(mx7 mx7Var) {
        this.a = mx7Var;
        mx7Var.a(new ql2(this, (byte) 4));
    }

    public final cj2 a() {
        hy2 hy2Var = (hy2) this.b.get();
        return hy2Var == null ? c : hy2Var.a();
    }

    public final boolean b() {
        hy2 hy2Var = (hy2) this.b.get();
        return hy2Var != null && hy2Var.b();
    }

    public final boolean c() {
        hy2 hy2Var = (hy2) this.b.get();
        return hy2Var != null && hy2Var.c();
    }

    public final void d(String str, long j, kc0 kc0Var) {
        String i = b50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new tt0((Object) str, j, (Object) kc0Var, (byte) 1));
    }
}
