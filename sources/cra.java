// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cra extends bra {
    public final /* synthetic */ dra H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cra(dra draVar, Context context, int i) {
        super(draVar.e, context, i, false);
        this.H = draVar;
    }

    @Override // bra, df9
    public final void f() {
        super.f();
        dra draVar = this.H;
        era eraVar = draVar.e;
        int i = draVar.a;
        int[] iArr = era.y2;
        ypa R = eraVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            draVar.d.f();
        }
        if (R != null) {
            toa toaVar = R.w;
            feb febVar = this.s;
            toaVar.e(febVar != null && (febVar.k() || (eraVar.f0() && this.s.g() > 0)), true);
        }
    }
}
