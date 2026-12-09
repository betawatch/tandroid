// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o8d extends d6 {
    public final /* synthetic */ q8d a;

    public o8d(q8d q8dVar) {
        this.a = q8dVar;
    }

    @Override // d6
    public final void b(int i) {
        q8d q8dVar = this.a;
        pa7 pa7Var = q8dVar.n;
        if (i == -1) {
            q8dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                q8d.a0(q8dVar.d, pa7Var, q8dVar.getParentActivity(), q8dVar.r, q8dVar.e);
            }
        } else if (pa7Var != null) {
            pa7Var.k.with_my_score = false;
            q8dVar.showDialog(nma.B0(q8dVar.getParentActivity(), pa7Var, null, false, q8dVar.h));
        }
    }
}
