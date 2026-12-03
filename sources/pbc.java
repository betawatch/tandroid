// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pbc {
    public final /* synthetic */ ybc a;
    public final /* synthetic */ bcc b;

    public pbc(bcc bccVar, ybc ybcVar) {
        this.b = bccVar;
        this.a = ybcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        bcc bccVar = this.b;
        rbc rbcVar = bccVar.n;
        if (z) {
            sc9 adapter = rbcVar.getAdapter();
            uab uabVar = bccVar.w;
            if (adapter == uabVar) {
                return;
            } else {
                rbcVar.setAdapter(uabVar);
            }
        } else {
            sc9 adapter2 = rbcVar.getAdapter();
            acc accVar = bccVar.s;
            if (adapter2 == accVar) {
                return;
            } else {
                rbcVar.setAdapter(accVar);
            }
        }
        if (rbcVar.getAdapter().b() > 0) {
            bccVar.r.h1(0, pl.M(58.0f) + (-rbcVar.getPaddingTop()) + bccVar.F, false);
        }
    }
}
