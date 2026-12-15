// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pb7 implements of9 {
    public final /* synthetic */ sb7 a;

    public pb7(sb7 sb7Var) {
        this.a = sb7Var;
    }

    @Override // of9
    public final void c(int i, View view) {
        sb7 sb7Var = this.a;
        if (sb7Var.a != 1 || sb7Var.r.f.size() <= 1) {
            return;
        }
        int f1 = ((xa7) sb7Var.r.f.get(i)).f1();
        boolean z = sb7Var.r.g.get(f1, false);
        boolean z2 = !z;
        if (sb7Var.r.g.size() == 1 && z) {
            return;
        }
        za7 za7Var = sb7Var.r;
        if (z) {
            za7Var.g.delete(f1);
        } else {
            za7Var.g.put(f1, z2);
        }
        if (view instanceof yd2) {
            ((yd2) view).p3(z2, z2, true);
        }
        sb7Var.l(true);
    }
}
