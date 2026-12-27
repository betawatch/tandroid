// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kub implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ lub b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ kub(lub lubVar, Runnable runnable, boolean z) {
        this.b = lubVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        lub lubVar = this.b;
        switch (b) {
            case 0:
                lubVar.g(runnable, z);
                break;
            default:
                runnable.run();
                lvb lvbVar = lubVar.a;
                js5 js5Var = lvbVar.X0;
                js5Var.a.t(qo6.M0(z ? 2131744110 : 2131744111, null), false, true);
                js5Var.invalidate();
                lvbVar.f(true, true);
                lvbVar.d0(true);
                lvbVar.M0.a(false, true);
                lvbVar.N0.b(true, true);
                lvbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ kub(lub lubVar, boolean z, Runnable runnable) {
        this.b = lubVar;
        this.d = z;
        this.c = runnable;
    }
}
