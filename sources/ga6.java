// default package

import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ga6 {
    public final pg5 a;
    public volatile ea6 b;

    public ga6(Looper looper, Object obj, String str) {
        this.a = new pg5(looper);
        r0f.i(obj, "Listener must not be null");
        r0f.f(str);
        this.b = new ea6(obj, str);
    }

    public final void a(fa6 fa6Var) {
        this.a.execute(new zt4((Object) this, (Object) fa6Var, (byte) 15));
    }
}
