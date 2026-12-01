// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t87 implements hb9 {
    public final /* synthetic */ w87 a;

    public t87(w87 w87Var) {
        this.a = w87Var;
    }

    @Override // hb9
    public final void c(int i, View view) {
        w87 w87Var = this.a;
        if (w87Var.a != 1 || w87Var.r.f.size() <= 1) {
            return;
        }
        int e1 = ((a87) w87Var.r.f.get(i)).e1();
        boolean z = w87Var.r.g.get(e1, false);
        boolean z2 = !z;
        if (w87Var.r.g.size() == 1 && z) {
            return;
        }
        c87 c87Var = w87Var.r;
        if (z) {
            c87Var.g.delete(e1);
        } else {
            c87Var.g.put(e1, z2);
        }
        if (view instanceof yc2) {
            ((yc2) view).o3(z2, z2, true);
        }
        w87Var.l(true);
    }
}
