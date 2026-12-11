// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f8d extends d6 {
    public final /* synthetic */ h8d a;

    public f8d(h8d h8dVar) {
        this.a = h8dVar;
    }

    @Override // d6
    public final void b(int i) {
        h8d h8dVar = this.a;
        ca7 ca7Var = h8dVar.n;
        if (i == -1) {
            h8dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                h8d.b0(h8dVar.d, ca7Var, h8dVar.getParentActivity(), h8dVar.r, h8dVar.e);
            }
        } else if (ca7Var != null) {
            ca7Var.k.with_my_score = false;
            h8dVar.showDialog(gma.B0(h8dVar.getParentActivity(), ca7Var, null, false, h8dVar.h));
        }
    }
}
