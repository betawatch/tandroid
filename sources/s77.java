// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s77 implements fa9 {
    public final /* synthetic */ v77 a;

    public s77(v77 v77Var) {
        this.a = v77Var;
    }

    @Override // fa9
    public final void d(int i, View view) {
        v77 v77Var = this.a;
        if (v77Var.a != 1 || v77Var.r.f.size() <= 1) {
            return;
        }
        int e1 = ((a77) v77Var.r.f.get(i)).e1();
        boolean z = v77Var.r.g.get(e1, false);
        boolean z2 = !z;
        if (v77Var.r.g.size() == 1 && z) {
            return;
        }
        c77 c77Var = v77Var.r;
        if (z) {
            c77Var.g.delete(e1);
        } else {
            c77Var.g.put(e1, z2);
        }
        if (view instanceof fc2) {
            ((fc2) view).o3(z2, z2, true);
        }
        v77Var.l(true);
    }
}
