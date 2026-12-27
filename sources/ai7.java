// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ai7 implements dn9 {
    public final /* synthetic */ di7 a;

    public ai7(di7 di7Var) {
        this.a = di7Var;
    }

    @Override // dn9
    public final void e(int i, View view) {
        di7 di7Var = this.a;
        if (di7Var.a != 1 || di7Var.r.f.size() <= 1) {
            return;
        }
        int i1 = ((hh7) di7Var.r.f.get(i)).i1();
        boolean z = di7Var.r.g.get(i1, false);
        boolean z2 = !z;
        if (di7Var.r.g.size() == 1 && z) {
            return;
        }
        jh7 jh7Var = di7Var.r;
        if (z) {
            jh7Var.g.delete(i1);
        } else {
            jh7Var.g.put(i1, z2);
        }
        if (view instanceof vf2) {
            ((vf2) view).B3(z2, z2, true);
        }
        di7Var.l(true);
    }
}
