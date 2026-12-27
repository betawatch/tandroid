// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ub1 extends go9 {
    public boolean a;
    public final /* synthetic */ fc1 b;

    public ub1(fc1 fc1Var) {
        this.b = fc1Var;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fc1 fc1Var = this.b;
        ArrayList arrayList = fc1Var.x;
        int K0 = fc1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(fc1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = fc1Var.c.j3.H.size();
            if (!fc1Var.I && !fc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                an.h3(new a31(this, (cc1) w50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            fc1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
