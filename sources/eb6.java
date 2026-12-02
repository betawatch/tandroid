// default package

import android.os.Looper;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class eb6 {
    public final mh5 a;
    public volatile cb6 b;

    public eb6(Looper looper, Object obj, String str) {
        this.a = new mh5(looper);
        x1f.i(obj, "Listener must not be null");
        x1f.f(str);
        this.b = new cb6(obj, str);
    }

    public final void a(db6 db6Var) {
        this.a.execute(new vu4((Object) this, (Object) db6Var, (byte) 15));
    }
}
