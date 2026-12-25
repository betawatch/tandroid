// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ttb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ utb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ttb(utb utbVar, Runnable runnable, boolean z) {
        this.b = utbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        utb utbVar = this.b;
        switch (b) {
            case 0:
                utbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                uub uubVar = utbVar.a;
                os5 os5Var = uubVar.X0;
                os5Var.a.t(uo6.M0(z ? 2131744110 : 2131744111, null), false, true);
                os5Var.invalidate();
                uubVar.f(true, true);
                uubVar.d0(true);
                uubVar.M0.a(false, true);
                uubVar.N0.b(true, true);
                uubVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ttb(utb utbVar, boolean z, Runnable runnable) {
        this.b = utbVar;
        this.d = z;
        this.c = runnable;
    }
}
