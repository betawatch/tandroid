// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g14 extends z66 {
    public boolean e;
    public final /* synthetic */ i14 f;

    public g14(i14 i14Var) {
        this.f = i14Var;
    }

    @Override // z66
    public final void a(RecyclerView recyclerView, qo9 qo9Var) {
        super.a(recyclerView, qo9Var);
        qo9Var.a.setPressed(false);
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        if (qo9Var.f != qo9Var2.f) {
            return false;
        }
        int b = qo9Var.b();
        int b2 = qo9Var2.b();
        i14 i14Var = this.f;
        f14 f14Var = i14Var.a;
        i14 i14Var2 = f14Var.f;
        int i = i14Var2.n;
        ArrayList arrayList = i14Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = i14Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            f14Var.j(b, b2);
            ((bp5) qo9Var.a).setDrawDivider(b2 != i14Var.r - 1);
            ((bp5) qo9Var2.a).setDrawDivider(b != i14Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        i14 i14Var = this.f;
        if (i != 0) {
            i14Var.b.P0(false);
            qo9Var.a.setPressed(true);
        } else if (this.e) {
            h14 h14Var = i14Var.f;
            if (h14Var != null) {
                h14Var.a();
            }
            this.e = false;
        }
    }
}
