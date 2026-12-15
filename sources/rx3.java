// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rx3 extends v06 {
    public boolean e;
    public final /* synthetic */ tx3 f;

    public rx3(tx3 tx3Var) {
        this.f = tx3Var;
    }

    @Override // v06
    public final void a(RecyclerView recyclerView, eh9 eh9Var) {
        super.a(recyclerView, eh9Var);
        eh9Var.a.setPressed(false);
    }

    @Override // v06
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        if (eh9Var.f != eh9Var2.f) {
            return false;
        }
        int b = eh9Var.b();
        int b2 = eh9Var2.b();
        tx3 tx3Var = this.f;
        qx3 qx3Var = tx3Var.a;
        tx3 tx3Var2 = qx3Var.f;
        int i = tx3Var2.n;
        ArrayList arrayList = tx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = tx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            qx3Var.j(b, b2);
            ((jj5) eh9Var.a).setDrawDivider(b2 != tx3Var.r - 1);
            ((jj5) eh9Var2.a).setDrawDivider(b != tx3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // v06
    public final void q(eh9 eh9Var, int i) {
        tx3 tx3Var = this.f;
        if (i != 0) {
            tx3Var.b.O0(false);
            eh9Var.a.setPressed(true);
        } else if (this.e) {
            sx3 sx3Var = tx3Var.f;
            if (sx3Var != null) {
                sx3Var.a();
            }
            this.e = false;
        }
    }
}
