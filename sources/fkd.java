// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class fkd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ rh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ rh0 f;

    public fkd(rh0 rh0Var, int i, Bundle bundle) {
        this.f = rh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = rh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(mv2 mv2Var);

    public final void c() {
        d();
        rh0 rh0Var = this.c;
        synchronized (rh0Var.q) {
            rh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
