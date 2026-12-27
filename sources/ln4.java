// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ln4 extends oa {
    public final /* synthetic */ mn4 d;

    public ln4(mn4 mn4Var) {
        this.d = mn4Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 8 || i == 7;
    }

    public final un9 F() {
        return this.d.m1.getAdapter();
    }

    @Override // un9
    public final int b() {
        return this.d.Y1.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((qn4) this.d.Y1.get(i)).a;
    }

    @Override // un9
    public final void f() {
        F().f();
    }

    @Override // un9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // un9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // un9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // un9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // un9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // un9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        ArrayList arrayList = this.d.Y1;
        qn4 qn4Var = (qn4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((qn4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((sn4) view).e(qn4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            ond ondVar = (ond) view;
            if (i3 == 6) {
                ondVar.setFixedSize(0);
                ondVar.setText(qn4Var.d);
                return;
            } else {
                ondVar.setFixedSize(12);
                ondVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        hn4 hn4Var = (hn4) view;
        hn4Var.a.setText(oo6.M0(2131751637, null));
        if (hn4Var.c != z) {
            hn4Var.c = z;
            hn4Var.setWillNotDraw(!z);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ondVar;
        mn4 mn4Var = this.d;
        if (i == 8) {
            ondVar = new hn4(mn4Var.getContext());
            hrd.h(fqd.b5, null, ondVar);
        } else if (i == 7) {
            kn4 kn4Var = new kn4(this, mn4Var.getContext(), mn4Var.a, mn4Var.S1.a);
            hrd.h(fqd.b5, null, kn4Var);
            ondVar = kn4Var;
        } else if (i == 6 || i == 3) {
            ondVar = new ond(mn4Var.getContext());
            hrd.h(fqd.U6, null, ondVar);
        } else {
            ondVar = new me(mn4Var, mn4Var.getContext());
        }
        return new zm9(ondVar);
    }
}
