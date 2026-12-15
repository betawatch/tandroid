// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qk1 extends nsc {
    public final Activity a;
    public final int b;
    public final int c;
    public final rxb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ rk1 f;

    public qk1(rk1 rk1Var, Activity activity, int i, long j, int i2, rxb rxbVar) {
        this.f = rk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = rxbVar;
        i();
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // nsc
    public final View d(int i) {
        return new pk1(this.f, this.a, i, this.b, this.c, new be((Object) this, i, (byte) 14), this.d);
    }

    @Override // nsc
    public final int e() {
        return this.e.size();
    }

    @Override // nsc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : fi6.M0(2131748063, null) : fi6.M0(2131748064, null);
    }

    @Override // nsc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((zhc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        rk1 rk1Var = this.f;
        if (!rk1Var.r.isEmpty()) {
            arrayList.add(zhc.F(1));
        }
        if (rk1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(zhc.F(0));
    }
}
