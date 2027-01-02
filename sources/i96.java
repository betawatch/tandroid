// default package

import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i96 {
    public final fg5 a;
    public volatile g96 b;

    public i96(Looper looper, Object obj, String str) {
        this.a = new fg5(looper);
        c7i.i(obj, "Listener must not be null");
        c7i.f(str);
        this.b = new g96(obj, str);
    }

    public final void a(h96 h96Var) {
        this.a.execute(new azg((Object) this, (Object) h96Var, (byte) 13));
    }
}
