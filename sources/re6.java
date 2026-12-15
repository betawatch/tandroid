// default package

import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class re6 {
    public final xk5 a;
    public volatile pe6 b;

    public re6(Looper looper, Object obj, String str) {
        this.a = new xk5(looper);
        l7f.i(obj, "Listener must not be null");
        l7f.f(str);
        this.b = new pe6(obj, str);
    }

    public final void a(qe6 qe6Var) {
        this.a.execute(new ww4((Object) this, (Object) qe6Var, (byte) 15));
    }
}
