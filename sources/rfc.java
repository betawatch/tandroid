// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rfc {
    public final /* synthetic */ agc a;
    public final /* synthetic */ dgc b;

    public rfc(dgc dgcVar, agc agcVar) {
        this.b = dgcVar;
        this.a = agcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        dgc dgcVar = this.b;
        tfc tfcVar = dgcVar.n;
        if (z) {
            fg9 adapter = tfcVar.getAdapter();
            teb tebVar = dgcVar.w;
            if (adapter == tebVar) {
                return;
            } else {
                tfcVar.setAdapter(tebVar);
            }
        } else {
            fg9 adapter2 = tfcVar.getAdapter();
            cgc cgcVar = dgcVar.s;
            if (adapter2 == cgcVar) {
                return;
            } else {
                tfcVar.setAdapter(cgcVar);
            }
        }
        if (tfcVar.getAdapter().b() > 0) {
            dgcVar.r.h1(0, bm.M(58.0f) + (-tfcVar.getPaddingTop()) + dgcVar.F, false);
        }
    }
}
