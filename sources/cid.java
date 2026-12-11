// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class cid {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ rh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ rh0 f;

    public cid(rh0 rh0Var, int i, Bundle bundle) {
        this.f = rh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = rh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(av2 av2Var);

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
