// default package

import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d70 {
    public final Handler a;
    public final c70 b;
    public final /* synthetic */ e70 c;

    public d70(e70 e70Var) {
        this.c = e70Var;
        Handler r = ayc.r(null);
        this.a = r;
        c70 c70Var = new c70(this);
        this.b = c70Var;
        e70Var.a.registerStreamEventCallback(new b70(r, (byte) 0), c70Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
