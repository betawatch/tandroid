// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lad extends d6 {
    public final /* synthetic */ nad a;

    public lad(nad nadVar) {
        this.a = nadVar;
    }

    @Override // d6
    public final void b(int i) {
        nad nadVar = this.a;
        bb7 bb7Var = nadVar.n;
        if (i == -1) {
            nadVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                nad.b0(nadVar.d, bb7Var, nadVar.getParentActivity(), nadVar.r, nadVar.e);
            }
        } else if (bb7Var != null) {
            bb7Var.k.with_my_score = false;
            nadVar.showDialog(una.B0(nadVar.getParentActivity(), bb7Var, null, false, nadVar.h));
        }
    }
}
