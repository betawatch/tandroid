// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m97 implements ac9 {
    public final /* synthetic */ p97 a;

    public m97(p97 p97Var) {
        this.a = p97Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        p97 p97Var = this.a;
        if (p97Var.a != 1 || p97Var.r.f.size() <= 1) {
            return;
        }
        int e1 = ((t87) p97Var.r.f.get(i)).e1();
        boolean z = p97Var.r.g.get(e1, false);
        boolean z2 = !z;
        if (p97Var.r.g.size() == 1 && z) {
            return;
        }
        v87 v87Var = p97Var.r;
        if (z) {
            v87Var.g.delete(e1);
        } else {
            v87Var.g.put(e1, z2);
        }
        if (view instanceof ld2) {
            ((ld2) view).o3(z2, z2, true);
        }
        p97Var.l(true);
    }
}
