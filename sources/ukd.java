// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ukd extends d6 {
    public final /* synthetic */ wkd a;

    public ukd(wkd wkdVar) {
        this.a = wkdVar;
    }

    @Override // d6
    public final void b(int i) {
        wkd wkdVar = this.a;
        ug7 ug7Var = wkdVar.n;
        if (i == -1) {
            wkdVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                wkd.h0(wkdVar.d, ug7Var, wkdVar.getParentActivity(), wkdVar.r, wkdVar.e);
            }
        } else if (ug7Var != null) {
            ug7Var.k.with_my_score = false;
            wkdVar.showDialog(tva.B0(wkdVar.getParentActivity(), ug7Var, null, false, wkdVar.h));
        }
    }
}
