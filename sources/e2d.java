// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e2d extends d6 {
    public final /* synthetic */ g2d a;

    public e2d(g2d g2dVar) {
        this.a = g2dVar;
    }

    @Override // d6
    public final void b(int i) {
        g2d g2dVar = this.a;
        y57 y57Var = g2dVar.n;
        if (i == -1) {
            g2dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                g2d.Y(g2dVar.d, y57Var, g2dVar.getParentActivity(), g2dVar.r, g2dVar.e);
            }
        } else if (y57Var != null) {
            y57Var.k.with_my_score = false;
            g2dVar.showDialog(xga.H0(g2dVar.getParentActivity(), y57Var, null, false, g2dVar.h));
        }
    }
}
