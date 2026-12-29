// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u0g extends c6 {
    public final /* synthetic */ w0g a;

    public u0g(w0g w0gVar) {
        this.a = w0gVar;
    }

    @Override // c6
    public final void b(int i) {
        w0g w0gVar = this.a;
        dc7 dc7Var = w0gVar.n;
        if (i == -1) {
            w0gVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                w0g.i0(w0gVar.d, dc7Var, w0gVar.getParentActivity(), w0gVar.r, w0gVar.e);
            }
        } else if (dc7Var != null) {
            dc7Var.k.with_my_score = false;
            w0gVar.showDialog(noa.C0(w0gVar.getParentActivity(), dc7Var, null, false, w0gVar.h));
        }
    }
}
