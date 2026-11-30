// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class bcd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ hg0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ hg0 f;

    public bcd(hg0 hg0Var, int i, Bundle bundle) {
        this.f = hg0Var;
        Boolean bool = Boolean.TRUE;
        this.c = hg0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ft2 ft2Var);

    public final void c() {
        d();
        hg0 hg0Var = this.c;
        synchronized (hg0Var.q) {
            hg0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
