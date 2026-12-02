// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class doa extends coa {
    public final /* synthetic */ eoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(eoa eoaVar, Context context, int i) {
        super(eoaVar.e, context, i, false);
        this.H = eoaVar;
    }

    @Override // coa, cc9
    public final void f() {
        super.f();
        eoa eoaVar = this.H;
        foa foaVar = eoaVar.e;
        int i = eoaVar.a;
        int[] iArr = foa.t2;
        zma P = foaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            eoaVar.d.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            xab xabVar = this.s;
            vlaVar.e(xabVar != null && (xabVar.k() || (foaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
