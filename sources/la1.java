// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class la1 extends xg9 {
    public boolean a;
    public final /* synthetic */ wa1 b;

    public la1(wa1 wa1Var) {
        this.b = wa1Var;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wa1 wa1Var = this.b;
        ArrayList arrayList = wa1Var.x;
        int K0 = wa1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(wa1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = wa1Var.c.h3.E.size();
            if (!wa1Var.F && !wa1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                bm.f3(new i41(this, (ta1) o40.h(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            wa1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
