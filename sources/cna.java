// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cna extends qoa {
    public final /* synthetic */ toa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cna(toa toaVar, Context context) {
        super(toaVar, context, 0, false);
        this.H = toaVar;
    }

    @Override // qoa, rc9
    public final void f() {
        super.f();
        toa toaVar = this.H;
        nna P = toaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            toaVar.g0.f();
        }
        if (P != null) {
            jma jmaVar = P.w;
            pbb pbbVar = this.s;
            jmaVar.e(pbbVar != null && (pbbVar.k() || (toaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
