// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class lhd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ gh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ gh0 f;

    public lhd(gh0 gh0Var, int i, Bundle bundle) {
        this.f = gh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = gh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(su2 su2Var);

    public final void c() {
        d();
        gh0 gh0Var = this.c;
        synchronized (gh0Var.q) {
            gh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
