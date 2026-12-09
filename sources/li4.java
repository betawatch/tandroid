// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class li4 extends oa {
    public final /* synthetic */ mi4 d;

    public li4(mi4 mi4Var) {
        this.d = mi4Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 8 || i == 7;
    }

    public final mf9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // mf9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((qi4) this.d.V1.get(i)).a;
    }

    @Override // mf9
    public final void f() {
        F().f();
    }

    @Override // mf9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // mf9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // mf9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // mf9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // mf9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // mf9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        ArrayList arrayList = this.d.V1;
        qi4 qi4Var = (qi4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((qi4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((ti4) view).e(qi4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            wtb wtbVar = (wtb) view;
            if (i3 == 6) {
                wtbVar.setFixedSize(0);
                wtbVar.setText(qi4Var.d);
                return;
            } else {
                wtbVar.setFixedSize(12);
                wtbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        hi4 hi4Var = (hi4) view;
        hi4Var.a.setText(kh6.M0(2131751672, null));
        if (hi4Var.c != z) {
            hi4Var.c = z;
            hi4Var.setWillNotDraw(!z);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View wtbVar;
        mi4 mi4Var = this.d;
        if (i == 8) {
            wtbVar = new hi4(mi4Var.getContext());
            lxb.h(nwb.h5, null, wtbVar);
        } else if (i == 7) {
            ki4 ki4Var = new ki4(this, mi4Var.getContext(), mi4Var.a, mi4Var.P1.a);
            lxb.h(nwb.h5, null, ki4Var);
            wtbVar = ki4Var;
        } else if (i == 6 || i == 3) {
            wtbVar = new wtb(mi4Var.getContext());
            lxb.h(nwb.a7, null, wtbVar);
        } else {
            wtbVar = new kd(mi4Var, mi4Var.getContext());
        }
        return new re9(wtbVar);
    }
}
