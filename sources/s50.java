// default package

import android.os.Handler;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s50 {
    public final Handler a;
    public final r50 b;
    public final /* synthetic */ t50 c;

    public s50(t50 t50Var) {
        this.c = t50Var;
        Handler q = spc.q(null);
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
