// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class om4 extends oa {
    public final /* synthetic */ pm4 d;

    public om4(pm4 pm4Var) {
        this.d = pm4Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 8 || i == 7;
    }

    public final gn9 F() {
        return this.d.m1.getAdapter();
    }

    @Override // gn9
    public final int b() {
        return this.d.Y1.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((tm4) this.d.Y1.get(i)).a;
    }

    @Override // gn9
    public final void f() {
        F().f();
    }

    @Override // gn9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // gn9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // gn9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // gn9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // gn9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // gn9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        ArrayList arrayList = this.d.Y1;
        tm4 tm4Var = (tm4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((tm4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((vm4) view).e(tm4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            r3c r3cVar = (r3c) view;
            if (i3 == 6) {
                r3cVar.setFixedSize(0);
                r3cVar.setText(tm4Var.d);
                return;
            } else {
                r3cVar.setFixedSize(12);
                r3cVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        lm4 lm4Var = (lm4) view;
        lm4Var.a.setText(on6.M0(2131751673, null));
        if (lm4Var.c != z) {
            lm4Var.c = z;
            lm4Var.setWillNotDraw(!z);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View r3cVar;
        pm4 pm4Var = this.d;
        if (i == 8) {
            r3cVar = new lm4(pm4Var.getContext());
            m7c.h(j6c.b5, null, r3cVar);
        } else if (i == 7) {
            nm4 nm4Var = new nm4(this, pm4Var.getContext(), pm4Var.a, pm4Var.S1.a);
            m7c.h(j6c.b5, null, nm4Var);
            r3cVar = nm4Var;
        } else if (i == 6 || i == 3) {
            r3cVar = new r3c(pm4Var.getContext());
            m7c.h(j6c.U6, null, r3cVar);
        } else {
            r3cVar = new ld(pm4Var, pm4Var.getContext());
        }
        return new lm9(r3cVar);
    }
}
