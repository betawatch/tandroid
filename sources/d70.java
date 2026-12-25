// default package

import android.os.Handler;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d70 {
    public final Handler a;
    public final c70 b;
    public final /* synthetic */ e70 c;

    public d70(e70 e70Var) {
        this.c = e70Var;
        Handler r = swc.r(null);
        this.a = r;
        c70 c70Var = new c70(this);
        this.b = c70Var;
        e70Var.a.registerStreamEventCallback(new b70(r, (byte) 0), c70Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
