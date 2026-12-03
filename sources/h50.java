// default package

import android.os.Handler;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class h50 {
    public final Handler a;
    public final g50 b;
    public final /* synthetic */ i50 c;

    public h50(i50 i50Var) {
        this.c = i50Var;
        Handler q = hic.q(null);
        this.a = q;
        g50 g50Var = new g50(this);
        this.b = g50Var;
        i50Var.a.registerStreamEventCallback(new f50(q, (byte) 0), g50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
