// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class obc {
    public final /* synthetic */ xbc a;
    public final /* synthetic */ acc b;

    public obc(acc accVar, xbc xbcVar) {
        this.b = accVar;
        this.a = xbcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        acc accVar = this.b;
        qbc qbcVar = accVar.n;
        if (z) {
            rc9 adapter = qbcVar.getAdapter();
            tab tabVar = accVar.w;
            if (adapter == tabVar) {
                return;
            } else {
                qbcVar.setAdapter(tabVar);
            }
        } else {
            rc9 adapter2 = qbcVar.getAdapter();
            zbc zbcVar = accVar.s;
            if (adapter2 == zbcVar) {
                return;
            } else {
                qbcVar.setAdapter(zbcVar);
            }
        }
        if (qbcVar.getAdapter().b() > 0) {
            accVar.r.h1(0, ol.M(58.0f) + (-qbcVar.getPaddingTop()) + accVar.F, false);
        }
    }
}
