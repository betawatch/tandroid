// default package

import android.os.Handler;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class t40 {
    public final Handler a;
    public final s40 b;
    public final /* synthetic */ u40 c;

    public t40(u40 u40Var) {
        this.c = u40Var;
        Handler q = mhc.q(null);
        this.a = q;
        s40 s40Var = new s40(this);
        this.b = s40Var;
        u40Var.a.registerStreamEventCallback(new r40(q, (byte) 0), s40Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
