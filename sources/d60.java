// default package

import android.os.Handler;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d60 {
    public final Handler a;
    public final c60 b;
    public final /* synthetic */ e60 c;

    public d60(e60 e60Var) {
        this.c = e60Var;
        Handler r = ovc.r(null);
        this.a = r;
        c60 c60Var = new c60(this);
        this.b = c60Var;
        e60Var.a.registerStreamEventCallback(new b60(r, (byte) 0), c60Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
