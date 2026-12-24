// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tdd extends d6 {
    public final /* synthetic */ vdd a;

    public tdd(vdd vddVar) {
        this.a = vddVar;
    }

    @Override // d6
    public final void b(int i) {
        vdd vddVar = this.a;
        fc7 fc7Var = vddVar.n;
        if (i == -1) {
            vddVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                vdd.a0(vddVar.d, fc7Var, vddVar.getParentActivity(), vddVar.r, vddVar.e);
            }
        } else if (fc7Var != null) {
            fc7Var.k.with_my_score = false;
            vddVar.showDialog(tpa.C0(vddVar.getParentActivity(), fc7Var, null, false, vddVar.h));
        }
    }
}
