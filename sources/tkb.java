// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tkb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ukb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tkb(ukb ukbVar, Runnable runnable, boolean z) {
        this.b = ukbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ukbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                ulb ulbVar = ukbVar.a;
                qm5 qm5Var = ulbVar.U0;
                qm5Var.a.t(hi6.M0(z ? 2131744217 : 2131744218, null), false, true);
                qm5Var.invalidate();
                ulbVar.f(true, true);
                ulbVar.d0(true);
                ulbVar.J0.a(false, true);
                ulbVar.K0.b(true, true);
                ulbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ tkb(ukb ukbVar, boolean z, Runnable runnable) {
        this.b = ukbVar;
        this.d = z;
        this.c = runnable;
    }
}
