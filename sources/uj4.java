// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uj4 extends ma {
    public final /* synthetic */ vj4 d;

    public uj4(vj4 vj4Var) {
        this.d = vj4Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 8 || i == 7;
    }

    public final of9 F() {
        return this.d.m1.getAdapter();
    }

    @Override // of9
    public final int b() {
        return this.d.Y1.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((zj4) this.d.Y1.get(i)).a;
    }

    @Override // of9
    public final void f() {
        F().f();
    }

    @Override // of9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // of9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // of9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // of9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // of9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // of9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        ArrayList arrayList = this.d.Y1;
        zj4 zj4Var = (zj4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((zj4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((bk4) view).e(zj4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            jge jgeVar = (jge) view;
            if (i3 == 6) {
                jgeVar.setFixedSize(0);
                jgeVar.setText(zj4Var.d);
                return;
            } else {
                jgeVar.setFixedSize(12);
                jgeVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        qj4 qj4Var = (qj4) view;
        qj4Var.a.setText(ki6.M0(2131751637, null));
        if (qj4Var.c != z) {
            qj4Var.c = z;
            qj4Var.setWillNotDraw(!z);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View jgeVar;
        vj4 vj4Var = this.d;
        if (i == 8) {
            jgeVar = new qj4(vj4Var.getContext());
            cke.h(aje.b5, null, jgeVar);
        } else if (i == 7) {
            tj4 tj4Var = new tj4(this, vj4Var.getContext(), vj4Var.a, vj4Var.S1.a);
            cke.h(aje.b5, null, tj4Var);
            jgeVar = tj4Var;
        } else if (i == 6 || i == 3) {
            jgeVar = new jge(vj4Var.getContext());
            cke.h(aje.U6, null, jgeVar);
        } else {
            jgeVar = new ie(vj4Var, vj4Var.getContext());
        }
        return new ue9(jgeVar);
    }
}
