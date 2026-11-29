// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o2d extends d6 {
    public final /* synthetic */ q2d a;

    public o2d(q2d q2dVar) {
        this.a = q2dVar;
    }

    @Override // d6
    public final void b(int i) {
        q2d q2dVar = this.a;
        s67 s67Var = q2dVar.n;
        if (i == -1) {
            q2dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                q2d.a0(q2dVar.d, s67Var, q2dVar.getParentActivity(), q2dVar.r, q2dVar.e);
            }
        } else if (s67Var != null) {
            s67Var.k.with_my_score = false;
            q2dVar.showDialog(dha.H0(q2dVar.getParentActivity(), s67Var, null, false, q2dVar.h));
        }
    }
}
