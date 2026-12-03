// default package

import android.os.Handler;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class g50 {
    public final Handler a;
    public final f50 b;
    public final /* synthetic */ h50 c;

    public g50(h50 h50Var) {
        this.c = h50Var;
        Handler q = hic.q(null);
        this.a = q;
        f50 f50Var = new f50(this);
        this.b = f50Var;
        h50Var.a.registerStreamEventCallback(new e50(q, (byte) 0), f50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
