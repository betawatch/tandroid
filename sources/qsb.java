// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qsb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rsb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qsb(rsb rsbVar, Runnable runnable, boolean z) {
        this.b = rsbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        rsb rsbVar = this.b;
        switch (b) {
            case 0:
                rsbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                qtb qtbVar = rsbVar.a;
                lr5 lr5Var = qtbVar.X0;
                lr5Var.a.t(on6.M0(z ? 2131744181 : 2131744182, null), false, true);
                lr5Var.invalidate();
                qtbVar.f(true, true);
                qtbVar.d0(true);
                qtbVar.M0.a(false, true);
                qtbVar.N0.b(true, true);
                qtbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ qsb(rsb rsbVar, boolean z, Runnable runnable) {
        this.b = rsbVar;
        this.d = z;
        this.c = runnable;
    }
}
