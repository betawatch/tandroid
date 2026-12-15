// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sx3 extends y06 {
    public boolean e;
    public final /* synthetic */ ux3 f;

    public sx3(ux3 ux3Var) {
        this.f = ux3Var;
    }

    @Override // y06
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        super.a(recyclerView, hh9Var);
        hh9Var.a.setPressed(false);
    }

    @Override // y06
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        if (hh9Var.f != hh9Var2.f) {
            return false;
        }
        int b = hh9Var.b();
        int b2 = hh9Var2.b();
        ux3 ux3Var = this.f;
        rx3 rx3Var = ux3Var.a;
        ux3 ux3Var2 = rx3Var.f;
        int i = ux3Var2.n;
        ArrayList arrayList = ux3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = ux3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            rx3Var.j(b, b2);
            ((mj5) hh9Var.a).setDrawDivider(b2 != ux3Var.r - 1);
            ((mj5) hh9Var2.a).setDrawDivider(b != ux3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // y06
    public final void q(hh9 hh9Var, int i) {
        ux3 ux3Var = this.f;
        if (i != 0) {
            ux3Var.b.O0(false);
            hh9Var.a.setPressed(true);
        } else if (this.e) {
            tx3 tx3Var = ux3Var.f;
            if (tx3Var != null) {
                tx3Var.a();
            }
            this.e = false;
        }
    }
}
