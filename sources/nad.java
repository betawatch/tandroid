// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nad extends d6 {
    public final /* synthetic */ pad a;

    public nad(pad padVar) {
        this.a = padVar;
    }

    @Override // d6
    public final void b(int i) {
        pad padVar = this.a;
        db7 db7Var = padVar.n;
        if (i == -1) {
            padVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                pad.b0(padVar.d, db7Var, padVar.getParentActivity(), padVar.r, padVar.e);
            }
        } else if (db7Var != null) {
            db7Var.k.with_my_score = false;
            padVar.showDialog(wna.B0(padVar.getParentActivity(), db7Var, null, false, padVar.h));
        }
    }
}
