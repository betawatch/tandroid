// default package

import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g50 {
    public final Handler a;
    public final f50 b;
    public final /* synthetic */ h50 c;

    public g50(h50 h50Var) {
        this.c = h50Var;
        Handler q = gic.q(null);
        this.a = q;
        f50 f50Var = new f50(this);
        this.b = f50Var;
        h50Var.a.registerStreamEventCallback(new e50(q, (byte) 0), f50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
