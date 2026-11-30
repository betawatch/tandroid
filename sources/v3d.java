// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v3d extends d6 {
    public final /* synthetic */ x3d a;

    public v3d(x3d x3dVar) {
        this.a = x3dVar;
    }

    @Override // d6
    public final void b(int i) {
        x3d x3dVar = this.a;
        a77 a77Var = x3dVar.n;
        if (i == -1) {
            x3dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                x3d.Z(x3dVar.d, a77Var, x3dVar.getParentActivity(), x3dVar.r, x3dVar.e);
            }
        } else if (a77Var != null) {
            a77Var.k.with_my_score = false;
            x3dVar.showDialog(dia.H0(x3dVar.getParentActivity(), a77Var, null, false, x3dVar.h));
        }
    }
}
