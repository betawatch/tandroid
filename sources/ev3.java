// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ev3 extends xv5 {
    public boolean e;
    public final /* synthetic */ gv3 f;

    public ev3(gv3 gv3Var) {
        this.f = gv3Var;
    }

    @Override // xv5
    public final void a(RecyclerView recyclerView, z89 z89Var) {
        super.a(recyclerView, z89Var);
        z89Var.a.setPressed(false);
    }

    @Override // xv5
    public final boolean o(RecyclerView recyclerView, z89 z89Var, z89 z89Var2) {
        if (z89Var.f != z89Var2.f) {
            return false;
        }
        int b = z89Var.b();
        int b2 = z89Var2.b();
        gv3 gv3Var = this.f;
        v62 v62Var = gv3Var.a;
        gv3 gv3Var2 = (gv3) v62Var.h;
        int i = gv3Var2.n;
        ArrayList arrayList = gv3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = gv3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            v62Var.j(b, b2);
            ((xe5) z89Var.a).setDrawDivider(b2 != gv3Var.r - 1);
            ((xe5) z89Var2.a).setDrawDivider(b != gv3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // xv5
    public final void q(z89 z89Var, int i) {
        gv3 gv3Var = this.f;
        if (i != 0) {
            gv3Var.b.P0(false);
            z89Var.a.setPressed(true);
        } else if (this.e) {
            fv3 fv3Var = gv3Var.f;
            if (fv3Var != null) {
                fv3Var.a();
            }
            this.e = false;
        }
    }
}
