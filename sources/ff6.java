// default package

import android.os.Looper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ff6 {
    public final kl5 a;
    public volatile df6 b;

    public ff6(Looper looper, Object obj, String str) {
        this.a = new kl5(looper);
        saf.i(obj, "Listener must not be null");
        saf.f(str);
        this.b = new df6(obj, str);
    }

    public final void a(ef6 ef6Var) {
        this.a.execute(new dx4((Object) this, (Object) ef6Var, (byte) 15));
    }
}
