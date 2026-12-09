// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class kid {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ qh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ qh0 f;

    public kid(qh0 qh0Var, int i, Bundle bundle) {
        this.f = qh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = qh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(bv2 bv2Var);

    public final void c() {
        d();
        qh0 qh0Var = this.c;
        synchronized (qh0Var.q) {
            qh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
