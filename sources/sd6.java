// default package

import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sd6 {
    public final zj5 a;
    public volatile qd6 b;

    public sd6(Looper looper, Object obj, String str) {
        this.a = new zj5(looper);
        f5f.i(obj, "Listener must not be null");
        f5f.f(str);
        this.b = new qd6(obj, str);
    }

    public final void a(rd6 rd6Var) {
        this.a.execute(new gw4((Object) this, (Object) rd6Var, (byte) 15));
    }
}
