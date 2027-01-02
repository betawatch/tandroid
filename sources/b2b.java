// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b2b extends xv5 {
    public int e = -1;
    public final /* synthetic */ i2b f;

    public b2b(i2b i2bVar) {
        this.f = i2bVar;
    }

    @Override // xv5
    public final int f(RecyclerView recyclerView, z89 z89Var) {
        return xv5.m(z89Var.f == 3 ? 0 : 15, 0);
    }

    @Override // xv5
    public final boolean o(RecyclerView recyclerView, z89 z89Var, z89 z89Var2) {
        int i = z89Var.f;
        if (i == 3 || i != z89Var2.f) {
            return false;
        }
        i2b i2bVar = this.f;
        if (i2bVar.L1 == null) {
            return false;
        }
        int b = z89Var.b();
        int b2 = z89Var2.b();
        i2bVar.L1.documents.add(b2, i2bVar.L1.documents.remove(b));
        i2bVar.m1.j(b, b2);
        this.e = b2;
        return true;
    }

    @Override // xv5
    public final void q(z89 z89Var, int i) {
        i2b i2bVar = this.f;
        if (i != 0 || i2bVar.o1 == null || this.e <= 0) {
            if (i == 2) {
                i2bVar.o1 = ((p0b) z89Var.a).getSticker();
            }
        } else {
            xle xleVar = new xle();
            xleVar.position = this.e;
            xleVar.sticker = ut6.d0(i2bVar.o1, "").document;
            this.e = -1;
            i2bVar.o1 = null;
        }
    }

    @Override // xv5
    public final void r(z89 z89Var) {
    }

    @Override // xv5
    public final void p(RecyclerView recyclerView, z89 z89Var, z89 z89Var2, int i, int i2, int i3) {
    }
}
