// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cv3 extends mw5 {
    public boolean e;
    public final /* synthetic */ ev3 f;

    public cv3(ev3 ev3Var) {
        this.f = ev3Var;
    }

    @Override // mw5
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override // mw5
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        if (ub9Var.f != ub9Var2.f) {
            return false;
        }
        int b = ub9Var.b();
        int b2 = ub9Var2.b();
        ev3 ev3Var = this.f;
        bv3 bv3Var = ev3Var.a;
        ev3 ev3Var2 = bv3Var.f;
        int i = ev3Var2.n;
        ArrayList arrayList = ev3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = ev3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            bv3Var.j(b, b2);
            ((df5) ub9Var.a).setDrawDivider(b2 != ev3Var.r - 1);
            ((df5) ub9Var2.a).setDrawDivider(b != ev3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // mw5
    public final void q(ub9 ub9Var, int i) {
        ev3 ev3Var = this.f;
        if (i != 0) {
            ev3Var.b.L0(false);
            ub9Var.a.setPressed(true);
        } else if (this.e) {
            dv3 dv3Var = ev3Var.f;
            if (dv3Var != null) {
                dv3Var.a();
            }
            this.e = false;
        }
    }
}
