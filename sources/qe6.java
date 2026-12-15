// default package

import android.os.Looper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qe6 {
    public final wk5 a;
    public volatile oe6 b;

    public qe6(Looper looper, Object obj, String str) {
        this.a = new wk5(looper);
        j7f.i(obj, "Listener must not be null");
        j7f.f(str);
        this.b = new oe6(obj, str);
    }

    public final void a(pe6 pe6Var) {
        this.a.execute(new vw4((Object) this, (Object) pe6Var, (byte) 15));
    }
}
