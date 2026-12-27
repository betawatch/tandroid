// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a5f extends d6 {
    public final /* synthetic */ c5f a;

    public a5f(c5f c5fVar) {
        this.a = c5fVar;
    }

    @Override // d6
    public final void b(int i) {
        c5f c5fVar = this.a;
        hh7 hh7Var = c5fVar.n;
        if (i == -1) {
            c5fVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                c5f.i0(c5fVar.d, hh7Var, c5fVar.getParentActivity(), c5fVar.r, c5fVar.e);
            }
        } else if (hh7Var != null) {
            hh7Var.k.with_my_score = false;
            c5fVar.showDialog(bwa.C0(c5fVar.getParentActivity(), hh7Var, null, false, c5fVar.h));
        }
    }
}
