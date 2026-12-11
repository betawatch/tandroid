// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ajb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bjb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ajb(bjb bjbVar, Runnable runnable, boolean z) {
        this.b = bjbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                bkb bkbVar = bjbVar.a;
                tl5 tl5Var = bkbVar.U0;
                tl5Var.a.t(jh6.M0(z ? 2131744233 : 2131744234, null), false, true);
                tl5Var.invalidate();
                bkbVar.f(true, true);
                bkbVar.d0(true);
                bkbVar.J0.a(false, true);
                bkbVar.K0.b(true, true);
                bkbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ajb(bjb bjbVar, boolean z, Runnable runnable) {
        this.b = bjbVar;
        this.d = z;
        this.c = runnable;
    }
}
