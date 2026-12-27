// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rgf {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ aj0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ aj0 f;

    public rgf(aj0 aj0Var, int i, Bundle bundle) {
        this.f = aj0Var;
        Boolean bool = Boolean.TRUE;
        this.c = aj0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(nx2 nx2Var);

    public final void c() {
        d();
        aj0 aj0Var = this.c;
        synchronized (aj0Var.q) {
            aj0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
