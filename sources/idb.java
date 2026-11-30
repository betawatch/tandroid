// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class idb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jdb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ idb(jdb jdbVar, Runnable runnable, boolean z) {
        this.b = jdbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jdbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                jeb jebVar = jdbVar.a;
                fh5 fh5Var = jebVar.U0;
                fh5Var.a.t(sc6.M0(z ? 2131744306 : 2131744307, null), false, true);
                fh5Var.invalidate();
                jebVar.f(true, true);
                jebVar.d0(true);
                jebVar.J0.a(false, true);
                jebVar.K0.b(true, true);
                jebVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ idb(jdb jdbVar, boolean z, Runnable runnable) {
        this.b = jdbVar;
        this.d = z;
        this.c = runnable;
    }
}
