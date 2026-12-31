// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pw3 extends zx5 {
    public boolean e;
    public final /* synthetic */ rw3 f;

    public pw3(rw3 rw3Var) {
        this.f = rw3Var;
    }

    @Override // zx5
    public final void a(RecyclerView recyclerView, rc9 rc9Var) {
        super.a(recyclerView, rc9Var);
        rc9Var.a.setPressed(false);
    }

    @Override // zx5
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        if (rc9Var.f != rc9Var2.f) {
            return false;
        }
        int b = rc9Var.b();
        int b2 = rc9Var2.b();
        rw3 rw3Var = this.f;
        l72 l72Var = rw3Var.a;
        rw3 rw3Var2 = (rw3) l72Var.h;
        int i = rw3Var2.n;
        ArrayList arrayList = rw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = rw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            l72Var.j(b, b2);
            ((tg5) rc9Var.a).setDrawDivider(b2 != rw3Var.r - 1);
            ((tg5) rc9Var2.a).setDrawDivider(b != rw3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // zx5
    public final void q(rc9 rc9Var, int i) {
        rw3 rw3Var = this.f;
        if (i != 0) {
            rw3Var.b.P0(false);
            rc9Var.a.setPressed(true);
        } else if (this.e) {
            qw3 qw3Var = rw3Var.f;
            if (qw3Var != null) {
                qw3Var.a();
            }
            this.e = false;
        }
    }
}
