// default package

import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b70 {
    public final Handler a;
    public final a70 b;
    public final /* synthetic */ c70 c;

    public b70(c70 c70Var) {
        this.c = c70Var;
        Handler r = ufe.r(null);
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
