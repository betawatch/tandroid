// default package

import android.os.Handler;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r50 {
    public final Handler a;
    public final q50 b;
    public final /* synthetic */ s50 c;

    public r50(s50 s50Var) {
        this.c = s50Var;
        Handler q = nkc.q(null);
        this.a = q;
        q50 q50Var = new q50(this);
        this.b = q50Var;
        s50Var.a.registerStreamEventCallback(new p50(q, (byte) 0), q50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
