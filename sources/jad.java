// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jad extends d6 {
    public final /* synthetic */ lad a;

    public jad(lad ladVar) {
        this.a = ladVar;
    }

    @Override // d6
    public final void b(int i) {
        lad ladVar = this.a;
        ab7 ab7Var = ladVar.n;
        if (i == -1) {
            ladVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                lad.b0(ladVar.d, ab7Var, ladVar.getParentActivity(), ladVar.r, ladVar.e);
            }
        } else if (ab7Var != null) {
            ab7Var.k.with_my_score = false;
            ladVar.showDialog(tna.B0(ladVar.getParentActivity(), ab7Var, null, false, ladVar.h));
        }
    }
}
