// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cka extends pla {
    public final /* synthetic */ sla H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cka(sla slaVar, Context context) {
        super(slaVar, context, 0, false);
        this.H = slaVar;
    }

    @Override // pla, r99
    public final void f() {
        super.f();
        sla slaVar = this.H;
        nka P = slaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            slaVar.g0.f();
        }
        if (P != null) {
            jja jjaVar = P.w;
            l8b l8bVar = this.s;
            jjaVar.e(l8bVar != null && (l8bVar.k() || (slaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
