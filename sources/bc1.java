// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bc1 extends lp9 {
    public boolean a;
    public final /* synthetic */ mc1 b;

    public bc1(mc1 mc1Var) {
        this.b = mc1Var;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mc1 mc1Var = this.b;
        ArrayList arrayList = mc1Var.x;
        int K0 = mc1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(mc1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = mc1Var.c.j3.H.size();
            if (!mc1Var.I && !mc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                cn.g3(new h31(this, (jc1) y50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            mc1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
