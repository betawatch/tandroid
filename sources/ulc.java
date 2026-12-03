// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ulc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pib b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ulc(pib pibVar, int i, long j) {
        this.b = pibVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        pib pibVar = this.b;
        switch (b) {
            case 0:
                wlc wlcVar = (wlc) pibVar.c;
                String str = gic.a;
                dc3 dc3Var = ((o84) wlcVar).a.s;
                bk R = dc3Var.R((r37) dc3Var.d.e);
                dc3Var.V(R, 1018, new zb3(R, i, j));
                break;
            default:
                wlc wlcVar2 = (wlc) pibVar.c;
                String str2 = gic.a;
                dc3 dc3Var2 = ((o84) wlcVar2).a.s;
                bk R2 = dc3Var2.R((r37) dc3Var2.d.e);
                dc3Var2.V(R2, 1021, new zb3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ ulc(pib pibVar, long j, int i) {
        this.b = pibVar;
        this.c = j;
        this.d = i;
    }
}
