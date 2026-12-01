// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tfb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ufb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tfb(ufb ufbVar, Runnable runnable, boolean z) {
        this.b = ufbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ufbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                ugb ugbVar = ufbVar.a;
                hj5 hj5Var = ugbVar.U0;
                hj5Var.a.t(ve6.M0(z ? 2131744306 : 2131744307, null), false, true);
                hj5Var.invalidate();
                ugbVar.f(true, true);
                ugbVar.d0(true);
                ugbVar.J0.a(false, true);
                ugbVar.K0.b(true, true);
                ugbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ tfb(ufb ufbVar, boolean z, Runnable runnable) {
        this.b = ufbVar;
        this.d = z;
        this.c = runnable;
    }
}
