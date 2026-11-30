// default package

import android.os.Handler;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j40 {
    public final Handler a;
    public final i40 b;
    public final /* synthetic */ k40 c;

    public j40(k40 k40Var) {
        this.c = k40Var;
        Handler q = xec.q(null);
        this.a = q;
        i40 i40Var = new i40(this);
        this.b = i40Var;
        k40Var.a.registerStreamEventCallback(new h40(q, (byte) 0), i40Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
