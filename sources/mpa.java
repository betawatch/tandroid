// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mpa extends bra {
    public final /* synthetic */ era H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpa(era eraVar, Context context) {
        super(eraVar, context, 0, false);
        this.H = eraVar;
    }

    @Override // bra, df9
    public final void f() {
        super.f();
        era eraVar = this.H;
        ypa R = eraVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            eraVar.g0.f();
        }
        if (R != null) {
            toa toaVar = R.w;
            feb febVar = this.s;
            toaVar.e(febVar != null && (febVar.k() || (eraVar.f0() && this.s.g() > 0)), true);
        }
    }
}
