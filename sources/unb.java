// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class unb extends d76 {
    public int f;
    public final /* synthetic */ bob g;

    public unb(bob bobVar) {
        this.g = bobVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // b76
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        int i = pp9Var.f;
        if (i == 3 || i != pp9Var2.f) {
            return false;
        }
        bob bobVar = this.g;
        if (bobVar.L1 == null) {
            return false;
        }
        int b = pp9Var.b();
        int b2 = pp9Var2.b();
        bobVar.L1.documents.add(b2, bobVar.L1.documents.remove(b));
        bobVar.m1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // b76
    public final void q(pp9 pp9Var, int i) {
        bob bobVar = this.g;
        if (i != 0 || bobVar.o1 == null || this.f <= 0) {
            if (i == 2) {
                bobVar.o1 = ((fmb) pp9Var.a).getSticker();
            }
        } else {
            thd thdVar = new thd();
            thdVar.position = this.f;
            thdVar.sticker = q57.d0(bobVar.o1, "").document;
            this.f = -1;
            bobVar.o1 = null;
        }
    }

    @Override // b76
    public final void r(pp9 pp9Var) {
    }

    @Override // b76
    public final void p(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
    }
}
