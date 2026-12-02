// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ala extends coa {
    public final /* synthetic */ foa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ala(foa foaVar, Context context) {
        super(foaVar, context, 0, true);
        this.H = foaVar;
    }

    @Override // coa, cc9
    public final void f() {
        super.f();
        foa foaVar = this.H;
        zma P = foaVar.P(9);
        if (P != null && P.n.getVisibility() == 0) {
            foaVar.i0.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            xab xabVar = this.s;
            vlaVar.e(xabVar != null && (xabVar.k() || (foaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
