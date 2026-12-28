// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qa1 extends ag9 {
    public boolean a;
    public final /* synthetic */ za1 b;

    public qa1(za1 za1Var) {
        this.b = za1Var;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        za1 za1Var = this.b;
        ArrayList arrayList = za1Var.x;
        int K0 = za1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(za1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = za1Var.c.j3.H.size();
            if (!za1Var.I && !za1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                nm.h3(new z11(this, (wa1) h50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            za1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
