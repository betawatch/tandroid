// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jnd extends d6 {
    public final /* synthetic */ lnd a;

    public jnd(lnd lndVar) {
        this.a = lndVar;
    }

    @Override // d6
    public final void b(int i) {
        lnd lndVar = this.a;
        fi7 fi7Var = lndVar.n;
        if (i == -1) {
            lndVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                lnd.h0(lndVar.d, fi7Var, lndVar.getParentActivity(), lndVar.r, lndVar.e);
            }
        } else if (fi7Var != null) {
            fi7Var.k.with_my_score = false;
            lndVar.showDialog(jxa.C0(lndVar.getParentActivity(), fi7Var, null, false, lndVar.h));
        }
    }
}
