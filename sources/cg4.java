// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cg4 extends la {
    public final /* synthetic */ dg4 d;

    public cg4(dg4 dg4Var) {
        this.d = dg4Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 8 || i == 7;
    }

    public final xa9 F() {
        return this.d.n1.getAdapter();
    }

    @Override // xa9
    public final int b() {
        return this.d.Z1.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((hg4) this.d.Z1.get(i)).a;
    }

    @Override // xa9
    public final void f() {
        F().f();
    }

    @Override // xa9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // xa9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // xa9
    public final void l(int i, int i2) {
        F().l(i + 1, i2);
    }

    @Override // xa9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // xa9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // xa9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList = this.d.Z1;
        hg4 hg4Var = (hg4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((hg4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((kg4) view).e(hg4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            fpb fpbVar = (fpb) view;
            if (i3 == 6) {
                fpbVar.setFixedSize(0);
                fpbVar.setText(hg4Var.d);
                return;
            } else {
                fpbVar.setFixedSize(12);
                fpbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        zf4 zf4Var = (zf4) view;
        zf4Var.a.setText(xd6.M0(2131751671, null));
        if (zf4Var.c != z) {
            zf4Var.c = z;
            zf4Var.setWillNotDraw(!z);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View fpbVar;
        dg4 dg4Var = this.d;
        if (i == 8) {
            fpbVar = new zf4(dg4Var.getContext());
            vsb.h(xrb.h5, null, fpbVar);
        } else if (i == 7) {
            bg4 bg4Var = new bg4(this, dg4Var.getContext(), dg4Var.a, dg4Var.T1.a);
            vsb.h(xrb.h5, null, bg4Var);
            fpbVar = bg4Var;
        } else if (i == 6 || i == 3) {
            fpbVar = new fpb(dg4Var.getContext());
            vsb.h(xrb.a7, null, fpbVar);
        } else {
            fpbVar = new zc(dg4Var, dg4Var.getContext());
        }
        return new ba9(fpbVar);
    }
}
