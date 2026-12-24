// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tx3 extends j16 {
    public boolean e;
    public final /* synthetic */ vx3 f;

    public tx3(vx3 vx3Var) {
        this.f = vx3Var;
    }

    @Override // j16
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        if (cj9Var.f != cj9Var2.f) {
            return false;
        }
        int b = cj9Var.b();
        int b2 = cj9Var2.b();
        vx3 vx3Var = this.f;
        sx3 sx3Var = vx3Var.a;
        vx3 vx3Var2 = sx3Var.f;
        int i = vx3Var2.n;
        ArrayList arrayList = vx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = vx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            sx3Var.j(b, b2);
            ((xj5) cj9Var.a).setDrawDivider(b2 != vx3Var.r - 1);
            ((xj5) cj9Var2.a).setDrawDivider(b != vx3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // j16
    public final void q(cj9 cj9Var, int i) {
        vx3 vx3Var = this.f;
        if (i != 0) {
            vx3Var.b.P0(false);
            cj9Var.a.setPressed(true);
        } else if (this.e) {
            ux3 ux3Var = vx3Var.f;
            if (ux3Var != null) {
                ux3Var.a();
            }
            this.e = false;
        }
    }
}
