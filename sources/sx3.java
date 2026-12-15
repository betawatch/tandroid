// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sx3 extends w06 {
    public boolean e;
    public final /* synthetic */ ux3 f;

    public sx3(ux3 ux3Var) {
        this.f = ux3Var;
    }

    @Override // w06
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        super.a(recyclerView, fh9Var);
        fh9Var.a.setPressed(false);
    }

    @Override // w06
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        if (fh9Var.f != fh9Var2.f) {
            return false;
        }
        int b = fh9Var.b();
        int b2 = fh9Var2.b();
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
            ((kj5) fh9Var.a).setDrawDivider(b2 != ux3Var.r - 1);
            ((kj5) fh9Var2.a).setDrawDivider(b != ux3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // w06
    public final void q(fh9 fh9Var, int i) {
        ux3 ux3Var = this.f;
        if (i != 0) {
            ux3Var.b.O0(false);
            fh9Var.a.setPressed(true);
        } else if (this.e) {
            tx3 tx3Var = ux3Var.f;
            if (tx3Var != null) {
                tx3Var.a();
            }
            this.e = false;
        }
    }
}
