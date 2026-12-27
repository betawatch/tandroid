// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cff {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ aj0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ aj0 f;

    public cff(aj0 aj0Var, int i, Bundle bundle) {
        this.f = aj0Var;
        Boolean bool = Boolean.TRUE;
        this.c = aj0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(mx2 mx2Var);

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
