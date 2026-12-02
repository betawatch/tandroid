// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
