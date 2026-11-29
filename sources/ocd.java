// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ocd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ ih0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ ih0 f;

    public ocd(ih0 ih0Var, int i, Bundle bundle) {
        this.f = ih0Var;
        Boolean bool = Boolean.TRUE;
        this.c = ih0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(cu2 cu2Var);

    public final void c() {
        d();
        ih0 ih0Var = this.c;
        synchronized (ih0Var.q) {
            ih0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
