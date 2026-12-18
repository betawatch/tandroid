// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mh7 implements pm9 {
    public final /* synthetic */ ph7 a;

    public mh7(ph7 ph7Var) {
        this.a = ph7Var;
    }

    @Override // pm9
    public final void d(int i, View view) {
        ph7 ph7Var = this.a;
        if (ph7Var.a != 1 || ph7Var.r.f.size() <= 1) {
            return;
        }
        int f1 = ((ug7) ph7Var.r.f.get(i)).f1();
        boolean z = ph7Var.r.g.get(f1, false);
        boolean z2 = !z;
        if (ph7Var.r.g.size() == 1 && z) {
            return;
        }
        wg7 wg7Var = ph7Var.r;
        if (z) {
            wg7Var.g.delete(f1);
        } else {
            wg7Var.g.put(f1, z2);
        }
        if (view instanceof bf2) {
            ((bf2) view).s3(z2, z2, true);
        }
        ph7Var.l(true);
    }
}
