// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oma extends boa {
    public final /* synthetic */ eoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oma(eoa eoaVar, Context context) {
        super(eoaVar, context, 0, false);
        this.H = eoaVar;
    }

    @Override // boa, bc9
    public final void f() {
        super.f();
        eoa eoaVar = this.H;
        zma P = eoaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            eoaVar.g0.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            wab wabVar = this.s;
            vlaVar.e(wabVar != null && (wabVar.k() || (eoaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
