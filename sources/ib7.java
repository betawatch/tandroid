// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ib7 implements ve9 {
    public final /* synthetic */ lb7 a;

    public ib7(lb7 lb7Var) {
        this.a = lb7Var;
    }

    @Override // ve9
    public final void d(int i, View view) {
        lb7 lb7Var = this.a;
        if (lb7Var.a != 1 || lb7Var.r.f.size() <= 1) {
            return;
        }
        int f1 = ((pa7) lb7Var.r.f.get(i)).f1();
        boolean z = lb7Var.r.g.get(f1, false);
        boolean z2 = !z;
        if (lb7Var.r.g.size() == 1 && z) {
            return;
        }
        ra7 ra7Var = lb7Var.r;
        if (z) {
            ra7Var.g.delete(f1);
        } else {
            ra7Var.g.put(f1, z2);
        }
        if (view instanceof vd2) {
            ((vd2) view).l3(z2, z2, true);
        }
        lb7Var.l(true);
    }
}
