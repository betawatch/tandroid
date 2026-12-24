// default package

import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gl6 {
    public final yq5 a;
    public volatile el6 b;

    public gl6(Looper looper, Object obj, String str) {
        this.a = new yq5(looper);
        zkf.i(obj, "Listener must not be null");
        zkf.f(str);
        this.b = new el6(obj, str);
    }

    public final void a(fl6 fl6Var) {
        this.a.execute(new mee((Object) this, (Object) fl6Var, (byte) 13));
    }
}
