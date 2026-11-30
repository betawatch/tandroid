// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q67 implements z89 {
    public final /* synthetic */ t67 a;

    public q67(t67 t67Var) {
        this.a = t67Var;
    }

    @Override // z89
    public final void e(int i, View view) {
        t67 t67Var = this.a;
        if (t67Var.a != 1 || t67Var.r.f.size() <= 1) {
            return;
        }
        int e1 = ((y57) t67Var.r.f.get(i)).e1();
        boolean z = t67Var.r.g.get(e1, false);
        boolean z2 = !z;
        if (t67Var.r.g.size() == 1 && z) {
            return;
        }
        a67 a67Var = t67Var.r;
        if (z) {
            a67Var.g.delete(e1);
        } else {
            a67Var.g.put(e1, z2);
        }
        if (view instanceof ec2) {
            ((ec2) view).o3(z2, z2, true);
        }
        t67Var.l(true);
    }
}
