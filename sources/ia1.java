// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ia1 extends si9 {
    public boolean a;
    public final /* synthetic */ ta1 b;

    public ia1(ta1 ta1Var) {
        this.b = ta1Var;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ta1 ta1Var = this.b;
        ArrayList arrayList = ta1Var.x;
        int K0 = ta1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ta1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = ta1Var.c.g3.E.size();
            if (!ta1Var.F && !ta1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                bm.g3(new f41(this, (qa1) o40.h(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            ta1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
