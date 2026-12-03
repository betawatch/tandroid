// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class roa extends qoa {
    public final /* synthetic */ soa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roa(soa soaVar, Context context, int i) {
        super(soaVar.e, context, i, false);
        this.H = soaVar;
    }

    @Override // qoa, rc9
    public final void f() {
        super.f();
        soa soaVar = this.H;
        toa toaVar = soaVar.e;
        int i = soaVar.a;
        int[] iArr = toa.t2;
        nna P = toaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            soaVar.d.f();
        }
        if (P != null) {
            jma jmaVar = P.w;
            pbb pbbVar = this.s;
            jmaVar.e(pbbVar != null && (pbbVar.k() || (toaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
