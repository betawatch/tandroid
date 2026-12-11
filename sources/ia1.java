// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ia1 extends pf9 {
    public boolean a;
    public final /* synthetic */ ta1 b;

    public ia1(ta1 ta1Var) {
        this.b = ta1Var;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ta1 ta1Var = this.b;
        ArrayList arrayList = ta1Var.x;
        int K0 = ta1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ta1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = ta1Var.c.h3.E.size();
            if (!ta1Var.F && !ta1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                am.f3(new i41(this, (qa1) j10.g(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            ta1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
