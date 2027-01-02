// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e8b implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ f8b b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ e8b(f8b f8bVar, Runnable runnable, boolean z) {
        this.b = f8bVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        f8b f8bVar = this.b;
        switch (b) {
            case 0:
                f8bVar.g(runnable, z);
                break;
            default:
                runnable.run();
                e9b e9bVar = f8bVar.a;
                uh5 uh5Var = e9bVar.X0;
                uh5Var.a.t(md6.M0(z ? 2131744039 : 2131744040, null), false, true);
                uh5Var.invalidate();
                e9bVar.f(true, true);
                e9bVar.d0(true);
                e9bVar.M0.a(false, true);
                e9bVar.N0.b(true, true);
                e9bVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ e8b(f8b f8bVar, boolean z, Runnable runnable) {
        this.b = f8bVar;
        this.d = z;
        this.c = runnable;
    }
}
