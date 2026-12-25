// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class cwd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ dj0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ dj0 f;

    public cwd(dj0 dj0Var, int i, Bundle bundle) {
        this.f = dj0Var;
        Boolean bool = Boolean.TRUE;
        this.c = dj0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(tx2 tx2Var);

    public final void c() {
        d();
        dj0 dj0Var = this.c;
        synchronized (dj0Var.q) {
            dj0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
