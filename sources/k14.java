// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k14 extends g76 {
    public boolean e;
    public final /* synthetic */ m14 f;

    public k14(m14 m14Var) {
        this.f = m14Var;
    }

    @Override // g76
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        super.a(recyclerView, vo9Var);
        vo9Var.a.setPressed(false);
    }

    @Override // g76
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        if (vo9Var.f != vo9Var2.f) {
            return false;
        }
        int b = vo9Var.b();
        int b2 = vo9Var2.b();
        m14 m14Var = this.f;
        j14 j14Var = m14Var.a;
        m14 m14Var2 = j14Var.f;
        int i = m14Var2.n;
        ArrayList arrayList = m14Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = m14Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            j14Var.j(b, b2);
            ((ip5) vo9Var.a).setDrawDivider(b2 != m14Var.r - 1);
            ((ip5) vo9Var2.a).setDrawDivider(b != m14Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // g76
    public final void q(vo9 vo9Var, int i) {
        m14 m14Var = this.f;
        if (i != 0) {
            m14Var.b.P0(false);
            vo9Var.a.setPressed(true);
        } else if (this.e) {
            l14 l14Var = m14Var.f;
            if (l14Var != null) {
                l14Var.a();
            }
            this.e = false;
        }
    }
}
