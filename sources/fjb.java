// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fjb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gjb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ fjb(gjb gjbVar, Runnable runnable, boolean z) {
        this.b = gjbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        gjb gjbVar = this.b;
        switch (b) {
            case 0:
                gjbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                gkb gkbVar = gjbVar.a;
                ul5 ul5Var = gkbVar.U0;
                ul5Var.a.t(kh6.M0(z ? 2131744247 : 2131744248, null), false, true);
                ul5Var.invalidate();
                gkbVar.f(true, true);
                gkbVar.d0(true);
                gkbVar.J0.a(false, true);
                gkbVar.K0.b(true, true);
                gkbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ fjb(gjb gjbVar, boolean z, Runnable runnable) {
        this.b = gjbVar;
        this.d = z;
        this.c = runnable;
    }
}
