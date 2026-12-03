// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tw3 extends ey5 {
    public boolean e;
    public final /* synthetic */ vw3 f;

    public tw3(vw3 vw3Var) {
        this.f = vw3Var;
    }

    @Override // ey5
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        super.a(recyclerView, od9Var);
        od9Var.a.setPressed(false);
    }

    @Override // ey5
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        if (od9Var.f != od9Var2.f) {
            return false;
        }
        int b = od9Var.b();
        int b2 = od9Var2.b();
        vw3 vw3Var = this.f;
        sw3 sw3Var = vw3Var.a;
        vw3 vw3Var2 = sw3Var.f;
        int i = vw3Var2.n;
        ArrayList arrayList = vw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = vw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            sw3Var.j(b, b2);
            ((ug5) od9Var.a).setDrawDivider(b2 != vw3Var.r - 1);
            ((ug5) od9Var2.a).setDrawDivider(b != vw3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // ey5
    public final void q(od9 od9Var, int i) {
        vw3 vw3Var = this.f;
        if (i != 0) {
            vw3Var.b.M0(false);
            od9Var.a.setPressed(true);
        } else if (this.e) {
            uw3 uw3Var = vw3Var.f;
            if (uw3Var != null) {
                uw3Var.a();
            }
            this.e = false;
        }
    }
}
