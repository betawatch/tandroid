// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mgb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ngb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ mgb(ngb ngbVar, Runnable runnable, boolean z) {
        this.b = ngbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                ngbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                nhb nhbVar = ngbVar.a;
                ak5 ak5Var = nhbVar.U0;
                ak5Var.a.t(of6.M0(z ? 2131744300 : 2131744301, null), false, true);
                ak5Var.invalidate();
                nhbVar.f(true, true);
                nhbVar.d0(true);
                nhbVar.J0.a(false, true);
                nhbVar.K0.b(true, true);
                nhbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ mgb(ngb ngbVar, boolean z, Runnable runnable) {
        this.b = ngbVar;
        this.d = z;
        this.c = runnable;
    }
}
