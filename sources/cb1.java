// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cb1 extends sn9 {
    public boolean a;
    public final /* synthetic */ nb1 b;

    public cb1(nb1 nb1Var) {
        this.b = nb1Var;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nb1 nb1Var = this.b;
        ArrayList arrayList = nb1Var.x;
        int K0 = nb1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(nb1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = nb1Var.c.k3.H.size();
            if (!nb1Var.I && !nb1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                cm.f3(new m21(this, (kb1) y40.g(1, arrayList), (byte) 8));
            }
        }
        if (i2 != 0 && this.a) {
            nb1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
