// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rub implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sub b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rub(sub subVar, Runnable runnable, boolean z) {
        this.b = subVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        sub subVar = this.b;
        switch (b) {
            case 0:
                subVar.g(runnable, z);
                break;
            default:
                runnable.run();
                svb svbVar = subVar.a;
                ss5 ss5Var = svbVar.X0;
                ss5Var.a.t(xo6.M0(z ? 2131744107 : 2131744108, null), false, true);
                ss5Var.invalidate();
                svbVar.f(true, true);
                svbVar.d0(true);
                svbVar.M0.a(false, true);
                svbVar.N0.b(true, true);
                svbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ rub(sub subVar, boolean z, Runnable runnable) {
        this.b = subVar;
        this.d = z;
        this.c = runnable;
    }
}
