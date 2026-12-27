// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ltb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mtb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ltb(mtb mtbVar, Runnable runnable, boolean z) {
        this.b = mtbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        mtb mtbVar = this.b;
        switch (b) {
            case 0:
                mtbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                nub nubVar = mtbVar.a;
                hs5 hs5Var = nubVar.X0;
                hs5Var.a.t(oo6.M0(z ? 2131744110 : 2131744111, null), false, true);
                hs5Var.invalidate();
                nubVar.f(true, true);
                nubVar.d0(true);
                nubVar.M0.a(false, true);
                nubVar.N0.b(true, true);
                nubVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ltb(mtb mtbVar, boolean z, Runnable runnable) {
        this.b = mtbVar;
        this.d = z;
        this.c = runnable;
    }
}
