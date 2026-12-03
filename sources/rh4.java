// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rh4 extends la {
    public final /* synthetic */ sh4 d;

    public rh4(sh4 sh4Var) {
        this.d = sh4Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 8 || i == 7;
    }

    public final rc9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // rc9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((wh4) this.d.V1.get(i)).a;
    }

    @Override // rc9
    public final void f() {
        F().f();
    }

    @Override // rc9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // rc9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // rc9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // rc9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // rc9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // rc9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3 = od9Var.f;
        View view = od9Var.a;
        ArrayList arrayList = this.d.V1;
        wh4 wh4Var = (wh4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((wh4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((ai4) view).e(wh4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            frb frbVar = (frb) view;
            if (i3 == 6) {
                frbVar.setFixedSize(0);
                frbVar.setText(wh4Var.d);
                return;
            } else {
                frbVar.setFixedSize(12);
                frbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        nh4 nh4Var = (nh4) view;
        nh4Var.a.setText(of6.M0(2131751671, null));
        if (nh4Var.c != z) {
            nh4Var.c = z;
            nh4Var.setWillNotDraw(!z);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View frbVar;
        sh4 sh4Var = this.d;
        if (i == 8) {
            frbVar = new nh4(sh4Var.getContext());
            uub.h(wtb.h5, null, frbVar);
        } else if (i == 7) {
            qh4 qh4Var = new qh4(this, sh4Var.getContext(), sh4Var.a, sh4Var.P1.a);
            uub.h(wtb.h5, null, qh4Var);
            frbVar = qh4Var;
        } else if (i == 6 || i == 3) {
            frbVar = new frb(sh4Var.getContext());
            uub.h(wtb.a7, null, frbVar);
        } else {
            frbVar = new gd(sh4Var, sh4Var.getContext());
        }
        return new vb9(frbVar);
    }
}
