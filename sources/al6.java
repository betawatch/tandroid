// default package

import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class al6 {
    public final pq5 a;
    public volatile yk6 b;

    public al6(Looper looper, Object obj, String str) {
        this.a = new pq5(looper);
        g4h.i(obj, "Listener must not be null");
        g4h.f(str);
        this.b = new yk6(obj, str);
    }

    public final void a(zk6 zk6Var) {
        this.a.execute(new sxf((Object) this, (Object) zk6Var, (byte) 13));
    }
}
