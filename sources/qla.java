// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qla extends pla {
    public final /* synthetic */ rla H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qla(rla rlaVar, Context context, int i) {
        super(rlaVar.e, context, i, false);
        this.H = rlaVar;
    }

    @Override // pla, r99
    public final void f() {
        super.f();
        rla rlaVar = this.H;
        sla slaVar = rlaVar.e;
        int i = rlaVar.a;
        int[] iArr = sla.t2;
        nka P = slaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            rlaVar.d.f();
        }
        if (P != null) {
            jja jjaVar = P.w;
            l8b l8bVar = this.s;
            jjaVar.e(l8bVar != null && (l8bVar.k() || (slaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
