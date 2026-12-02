// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ngb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ogb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ngb(ogb ogbVar, Runnable runnable, boolean z) {
        this.b = ogbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ogb ogbVar = this.b;
        switch (b) {
            case 0:
                ogbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                ohb ohbVar = ogbVar.a;
                bk5 bk5Var = ohbVar.U0;
                bk5Var.a.t(pf6.M0(z ? 2131744300 : 2131744301, null), false, true);
                bk5Var.invalidate();
                ohbVar.f(true, true);
                ohbVar.d0(true);
                ohbVar.J0.a(false, true);
                ohbVar.K0.b(true, true);
                ohbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ngb(ogb ogbVar, boolean z, Runnable runnable) {
        this.b = ogbVar;
        this.d = z;
        this.c = runnable;
    }
}
