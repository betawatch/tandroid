// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rdb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sdb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rdb(sdb sdbVar, Runnable runnable, boolean z) {
        this.b = sdbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                sdbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                seb sebVar = sdbVar.a;
                ai5 ai5Var = sebVar.U0;
                ai5Var.a.t(nd6.M0(z ? 2131744282 : 2131744283, null), false, true);
                ai5Var.invalidate();
                sebVar.f(true, true);
                sebVar.d0(true);
                sebVar.J0.a(false, true);
                sebVar.K0.b(true, true);
                sebVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ rdb(sdb sdbVar, boolean z, Runnable runnable) {
        this.b = sdbVar;
        this.d = z;
        this.c = runnable;
    }
}
