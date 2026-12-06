// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class da1 extends ue9 {
    public boolean a;
    public final /* synthetic */ oa1 b;

    public da1(oa1 oa1Var) {
        this.b = oa1Var;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oa1 oa1Var = this.b;
        ArrayList arrayList = oa1Var.x;
        int K0 = oa1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(oa1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = oa1Var.c.h3.E.size();
            if (!oa1Var.F && !oa1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                ul.e3(new d41(this, (la1) f10.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            oa1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
