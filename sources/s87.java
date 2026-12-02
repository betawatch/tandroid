// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s87 implements ib9 {
    public final /* synthetic */ v87 a;

    public s87(v87 v87Var) {
        this.a = v87Var;
    }

    @Override // ib9
    public final void c(int i, View view) {
        v87 v87Var = this.a;
        if (v87Var.a != 1 || v87Var.r.f.size() <= 1) {
            return;
        }
        int e1 = ((z77) v87Var.r.f.get(i)).e1();
        boolean z = v87Var.r.g.get(e1, false);
        boolean z2 = !z;
        if (v87Var.r.g.size() == 1 && z) {
            return;
        }
        b87 b87Var = v87Var.r;
        if (z) {
            b87Var.g.delete(e1);
        } else {
            b87Var.g.put(e1, z2);
        }
        if (view instanceof yc2) {
            ((yc2) view).o3(z2, z2, true);
        }
        v87Var.l(true);
    }
}
