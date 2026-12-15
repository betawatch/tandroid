// default package

import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class s50 {
    public final Handler a;
    public final r50 b;
    public final /* synthetic */ t50 c;

    public s50(t50 t50Var) {
        this.c = t50Var;
        Handler q = smc.q(null);
        this.a = q;
        r50 r50Var = new r50(this);
        this.b = r50Var;
        t50Var.a.registerStreamEventCallback(new q50(q, (byte) 0), r50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
