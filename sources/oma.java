// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class oma extends coa {
    public final /* synthetic */ foa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oma(foa foaVar, Context context) {
        super(foaVar, context, 0, false);
        this.H = foaVar;
    }

    @Override // coa, cc9
    public final void f() {
        super.f();
        foa foaVar = this.H;
        zma P = foaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            foaVar.g0.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            xab xabVar = this.s;
            vlaVar.e(xabVar != null && (xabVar.k() || (foaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
