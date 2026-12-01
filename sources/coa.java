// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class coa extends boa {
    public final /* synthetic */ doa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coa(doa doaVar, Context context, int i) {
        super(doaVar.e, context, i, false);
        this.H = doaVar;
    }

    @Override // boa, bc9
    public final void f() {
        super.f();
        doa doaVar = this.H;
        eoa eoaVar = doaVar.e;
        int i = doaVar.a;
        int[] iArr = eoa.t2;
        zma P = eoaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            doaVar.d.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            wab wabVar = this.s;
            vlaVar.e(wabVar != null && (wabVar.k() || (eoaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
