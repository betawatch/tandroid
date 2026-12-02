// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sh4 extends la {
    public final /* synthetic */ th4 d;

    public sh4(th4 th4Var) {
        this.d = th4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 8 || i == 7;
    }

    public final sc9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // sc9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((xh4) this.d.V1.get(i)).a;
    }

    @Override // sc9
    public final void f() {
        F().f();
    }

    @Override // sc9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // sc9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // sc9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // sc9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // sc9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // sc9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.d.V1;
        xh4 xh4Var = (xh4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((xh4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((bi4) view).e(xh4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            grb grbVar = (grb) view;
            if (i3 == 6) {
                grbVar.setFixedSize(0);
                grbVar.setText(xh4Var.d);
                return;
            } else {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        oh4 oh4Var = (oh4) view;
        oh4Var.a.setText(pf6.M0(2131751671, null));
        if (oh4Var.c != z) {
            oh4Var.c = z;
            oh4Var.setWillNotDraw(!z);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View grbVar;
        th4 th4Var = this.d;
        if (i == 8) {
            grbVar = new oh4(th4Var.getContext());
            vub.h(xtb.h5, null, grbVar);
        } else if (i == 7) {
            rh4 rh4Var = new rh4(this, th4Var.getContext(), th4Var.a, th4Var.P1.a);
            vub.h(xtb.h5, null, rh4Var);
            grbVar = rh4Var;
        } else if (i == 6 || i == 3) {
            grbVar = new grb(th4Var.getContext());
            vub.h(xtb.a7, null, grbVar);
        } else {
            grbVar = new gd(th4Var, th4Var.getContext());
        }
        return new wb9(grbVar);
    }
}
