// default package

import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lb6 {
    public final bi5 a;
    public volatile jb6 b;

    public lb6(Looper looper, Object obj, String str) {
        this.a = new bi5(looper);
        z6i.i(obj, "Listener must not be null");
        z6i.f(str);
        this.b = new jb6(obj, str);
    }

    public final void a(kb6 kb6Var) {
        this.a.execute(new hzg((Object) this, (Object) kb6Var, (byte) 13));
    }
}
