// default package

import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b70 {
    public final Handler a;
    public final a70 b;
    public final /* synthetic */ c70 c;

    public b70(c70 c70Var) {
        this.c = c70Var;
        Handler r = ghe.r(null);
        this.a = r;
        a70 a70Var = new a70(this);
        this.b = a70Var;
        c70Var.a.registerStreamEventCallback(new z60(r, (byte) 0), a70Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
