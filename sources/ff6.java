// default package

import android.os.Looper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ff6 {
    public final kl5 a;
    public volatile df6 b;

    public ff6(Looper looper, Object obj, String str) {
        this.a = new kl5(looper);
        raf.i(obj, "Listener must not be null");
        raf.f(str);
        this.b = new df6(obj, str);
    }

    public final void a(ef6 ef6Var) {
        this.a.execute(new dx4((Object) this, (Object) ef6Var, (byte) 15));
    }
}
