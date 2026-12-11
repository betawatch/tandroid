// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bx3 extends xz5 {
    public boolean e;
    public final /* synthetic */ dx3 f;

    public bx3(dx3 dx3Var) {
        this.f = dx3Var;
    }

    @Override // xz5
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        super.a(recyclerView, zf9Var);
        zf9Var.a.setPressed(false);
    }

    @Override // xz5
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        if (zf9Var.f != zf9Var2.f) {
            return false;
        }
        int b = zf9Var.b();
        int b2 = zf9Var2.b();
        dx3 dx3Var = this.f;
        ax3 ax3Var = dx3Var.a;
        dx3 dx3Var2 = ax3Var.f;
        int i = dx3Var2.n;
        ArrayList arrayList = dx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = dx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            ax3Var.j(b, b2);
            ((mi5) zf9Var.a).setDrawDivider(b2 != dx3Var.r - 1);
            ((mi5) zf9Var2.a).setDrawDivider(b != dx3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // xz5
    public final void q(zf9 zf9Var, int i) {
        dx3 dx3Var = this.f;
        if (i != 0) {
            dx3Var.b.N0(false);
            zf9Var.a.setPressed(true);
        } else if (this.e) {
            cx3 cx3Var = dx3Var.f;
            if (cx3Var != null) {
                cx3Var.a();
            }
            this.e = false;
        }
    }
}
