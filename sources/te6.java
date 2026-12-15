// default package

import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class te6 {
    public final zk5 a;
    public volatile re6 b;

    public te6(Looper looper, Object obj, String str) {
        this.a = new zk5(looper);
        n7f.i(obj, "Listener must not be null");
        n7f.f(str);
        this.b = new re6(obj, str);
    }

    public final void a(se6 se6Var) {
        this.a.execute(new yw4((Object) this, (Object) se6Var, (byte) 15));
    }
}
