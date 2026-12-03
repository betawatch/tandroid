// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                ck5 ck5Var = ohbVar.U0;
                ck5Var.a.t(qf6.M0(z ? 2131744298 : 2131744299, null), false, true);
                ck5Var.invalidate();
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
