// default package

import android.os.Handler;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j50 {
    public final Handler a;
    public final i50 b;
    public final /* synthetic */ k50 c;

    public j50(k50 k50Var) {
        this.c = k50Var;
        Handler q = ifc.q(null);
        this.a = q;
        i50 i50Var = new i50(this);
        this.b = i50Var;
        k50Var.a.registerStreamEventCallback(new h50(q, (byte) 0), i50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
