// default package

import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eb6 {
    public final nh5 a;
    public volatile cb6 b;

    public eb6(Looper looper, Object obj, String str) {
        this.a = new nh5(looper);
        w1f.i(obj, "Listener must not be null");
        w1f.f(str);
        this.b = new cb6(obj, str);
    }

    public final void a(db6 db6Var) {
        this.a.execute(new wu4((Object) this, (Object) db6Var, (byte) 15));
    }
}
