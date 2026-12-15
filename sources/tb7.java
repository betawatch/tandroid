// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tb7 implements rf9 {
    public final /* synthetic */ wb7 a;

    public tb7(wb7 wb7Var) {
        this.a = wb7Var;
    }

    @Override // rf9
    public final void c(int i, View view) {
        wb7 wb7Var = this.a;
        if (wb7Var.a != 1 || wb7Var.r.f.size() <= 1) {
            return;
        }
        int f1 = ((ab7) wb7Var.r.f.get(i)).f1();
        boolean z = wb7Var.r.g.get(f1, false);
        boolean z2 = !z;
        if (wb7Var.r.g.size() == 1 && z) {
            return;
        }
        cb7 cb7Var = wb7Var.r;
        if (z) {
            cb7Var.g.delete(f1);
        } else {
            cb7Var.g.put(f1, z2);
        }
        if (view instanceof yd2) {
            ((yd2) view).q3(z2, z2, true);
        }
        wb7Var.l(true);
    }
}
