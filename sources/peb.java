// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class peb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qeb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ peb(qeb qebVar, Runnable runnable, boolean z) {
        this.b = qebVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.g(runnable, z);
                break;
            default:
                runnable.run();
                qfb qfbVar = qebVar.a;
                ji5 ji5Var = qfbVar.U0;
                ji5Var.a.t(xd6.M0(z ? 2131744306 : 2131744307, null), false, true);
                ji5Var.invalidate();
                qfbVar.f(true, true);
                qfbVar.d0(true);
                qfbVar.J0.a(false, true);
                qfbVar.K0.b(true, true);
                qfbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ peb(qeb qebVar, boolean z, Runnable runnable) {
        this.b = qebVar;
        this.d = z;
        this.c = runnable;
    }
}
