// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a5d extends d6 {
    public final /* synthetic */ c5d a;

    public a5d(c5d c5dVar) {
        this.a = c5dVar;
    }

    @Override // d6
    public final void b(int i) {
        c5d c5dVar = this.a;
        z77 z77Var = c5dVar.n;
        if (i == -1) {
            c5dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                c5d.a0(c5dVar.d, z77Var, c5dVar.getParentActivity(), c5dVar.r, c5dVar.e);
            }
        } else if (z77Var != null) {
            z77Var.k.with_my_score = false;
            c5dVar.showDialog(jja.B0(c5dVar.getParentActivity(), z77Var, null, false, c5dVar.h));
        }
    }
}
