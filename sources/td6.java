// default package

import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class td6 {
    public final ak5 a;
    public volatile rd6 b;

    public td6(Looper looper, Object obj, String str) {
        this.a = new ak5(looper);
        o5f.i(obj, "Listener must not be null");
        o5f.f(str);
        this.b = new rd6(obj, str);
    }

    public final void a(sd6 sd6Var) {
        this.a.execute(new iw4((Object) this, (Object) sd6Var, (byte) 15));
    }
}
