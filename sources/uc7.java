// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uc7 implements qg9 {
    public final /* synthetic */ wc7 a;

    public uc7(wc7 wc7Var) {
        this.a = wc7Var;
    }

    @Override // qg9
    public final void f(int i, View view) {
        wc7 wc7Var = this.a;
        if (wc7Var.a != 1 || wc7Var.r.f.size() <= 1) {
            return;
        }
        int j1 = ((dc7) wc7Var.r.f.get(i)).j1();
        boolean z = wc7Var.r.g.get(j1, false);
        boolean z2 = !z;
        if (wc7Var.r.g.size() == 1 && z) {
            return;
        }
        fc7 fc7Var = wc7Var.r;
        if (z) {
            fc7Var.g.delete(j1);
        } else {
            fc7Var.g.put(j1, z2);
        }
        if (view instanceof pd2) {
            ((pd2) view).D3(z2, z2, true);
        }
        wc7Var.l(true);
    }
}
