// default package

import android.os.Handler;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j40 {
    public final Handler a;
    public final i40 b;
    public final /* synthetic */ k40 c;

    public j40(k40 k40Var) {
        this.c = k40Var;
        Handler q = egc.q(null);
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
