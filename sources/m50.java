// default package

import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m50 {
    public final Handler a;
    public final l50 b;
    public final /* synthetic */ n50 c;

    public m50(n50 n50Var) {
        this.c = n50Var;
        Handler q = dkc.q(null);
        this.a = q;
        l50 l50Var = new l50(this);
        this.b = l50Var;
        n50Var.a.registerStreamEventCallback(new k50(q, (byte) 0), l50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
