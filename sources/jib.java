// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class jib implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kib b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ jib(kib kibVar, Runnable runnable, boolean z) {
        this.b = kibVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                kibVar.g(runnable, z);
                break;
            default:
                runnable.run();
                kjb kjbVar = kibVar.a;
                qk5 qk5Var = kjbVar.U0;
                qk5Var.a.t(fg6.M0(z ? 2131744256 : 2131744257, null), false, true);
                qk5Var.invalidate();
                kjbVar.f(true, true);
                kjbVar.d0(true);
                kjbVar.J0.a(false, true);
                kjbVar.K0.b(true, true);
                kjbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ jib(kib kibVar, boolean z, Runnable runnable) {
        this.b = kibVar;
        this.d = z;
        this.c = runnable;
    }
}
