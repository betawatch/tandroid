// default package

import android.os.Handler;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
