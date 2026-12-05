// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aib implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bib b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ aib(bib bibVar, Runnable runnable, boolean z) {
        this.b = bibVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        bib bibVar = this.b;
        switch (b) {
            case 0:
                bibVar.g(runnable, z);
                break;
            default:
                runnable.run();
                bjb bjbVar = bibVar.a;
                kk5 kk5Var = bjbVar.U0;
                kk5Var.a.t(ag6.M0(z ? 2131744255 : 2131744256, null), false, true);
                kk5Var.invalidate();
                bjbVar.f(true, true);
                bjbVar.d0(true);
                bjbVar.J0.a(false, true);
                bjbVar.K0.b(true, true);
                bjbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ aib(bib bibVar, boolean z, Runnable runnable) {
        this.b = bibVar;
        this.d = z;
        this.c = runnable;
    }
}
