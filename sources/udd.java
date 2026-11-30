// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class udd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ hg0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ hg0 f;

    public udd(hg0 hg0Var, int i, Bundle bundle) {
        this.f = hg0Var;
        Boolean bool = Boolean.TRUE;
        this.c = hg0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(gt2 gt2Var);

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
