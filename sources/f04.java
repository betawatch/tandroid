// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f04 extends b66 {
    public boolean e;
    public final /* synthetic */ h04 f;

    public f04(h04 h04Var) {
        this.f = h04Var;
    }

    @Override // b66
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        super.a(recyclerView, co9Var);
        co9Var.a.setPressed(false);
    }

    @Override // b66
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        if (co9Var.f != co9Var2.f) {
            return false;
        }
        int b = co9Var.b();
        int b2 = co9Var2.b();
        h04 h04Var = this.f;
        e04 e04Var = h04Var.a;
        h04 h04Var2 = e04Var.f;
        int i = h04Var2.n;
        ArrayList arrayList = h04Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = h04Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            e04Var.j(b, b2);
            ((fo5) co9Var.a).setDrawDivider(b2 != h04Var.r - 1);
            ((fo5) co9Var2.a).setDrawDivider(b != h04Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // b66
    public final void q(co9 co9Var, int i) {
        h04 h04Var = this.f;
        if (i != 0) {
            h04Var.b.O0(false);
            co9Var.a.setPressed(true);
        } else if (this.e) {
            g04 g04Var = h04Var.f;
            if (g04Var != null) {
                g04Var.a();
            }
            this.e = false;
        }
    }
}
