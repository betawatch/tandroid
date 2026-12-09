// default package

import android.os.Handler;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r50 {
    public final Handler a;
    public final q50 b;
    public final /* synthetic */ s50 c;

    public r50(s50 s50Var) {
        this.c = s50Var;
        Handler q = wkc.q(null);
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
