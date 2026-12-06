// default package

import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oc6 {
    public final wi5 a;
    public volatile mc6 b;

    public oc6(Looper looper, Object obj, String str) {
        this.a = new wi5(looper);
        r4f.i(obj, "Listener must not be null");
        r4f.f(str);
        this.b = new mc6(obj, str);
    }

    public final void a(nc6 nc6Var) {
        this.a.execute(new dw4((Object) this, (Object) nc6Var, (byte) 15));
    }
}
