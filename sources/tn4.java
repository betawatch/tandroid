// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tn4 extends oa {
    public final /* synthetic */ un4 d;

    public tn4(un4 un4Var) {
        this.d = un4Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 8 || i == 7;
    }

    public final zo9 F() {
        return this.d.m1.getAdapter();
    }

    @Override // zo9
    public final int b() {
        return this.d.Y1.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((yn4) this.d.Y1.get(i)).a;
    }

    @Override // zo9
    public final void f() {
        F().f();
    }

    @Override // zo9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // zo9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // zo9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // zo9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // zo9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // zo9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList = this.d.Y1;
        yn4 yn4Var = (yn4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((yn4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((ao4) view).e(yn4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            s5c s5cVar = (s5c) view;
            if (i3 == 6) {
                s5cVar.setFixedSize(0);
                s5cVar.setText(yn4Var.d);
                return;
            } else {
                s5cVar.setFixedSize(12);
                s5cVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        pn4 pn4Var = (pn4) view;
        pn4Var.a.setText(xo6.M0(2131751637, null));
        if (pn4Var.c != z) {
            pn4Var.c = z;
            pn4Var.setWillNotDraw(!z);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View s5cVar;
        un4 un4Var = this.d;
        if (i == 8) {
            s5cVar = new pn4(un4Var.getContext());
            n9c.h(l8c.b5, null, s5cVar);
        } else if (i == 7) {
            sn4 sn4Var = new sn4(this, un4Var.getContext(), un4Var.a, un4Var.S1.a);
            n9c.h(l8c.b5, null, sn4Var);
            s5cVar = sn4Var;
        } else if (i == 6 || i == 3) {
            s5cVar = new s5c(un4Var.getContext());
            n9c.h(l8c.U6, null, s5cVar);
        } else {
            s5cVar = new me(un4Var, un4Var.getContext());
        }
        return new eo9(s5cVar);
    }
}
