// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ufb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vfb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ufb(vfb vfbVar, Runnable runnable, boolean z) {
        this.b = vfbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                vfbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                vgb vgbVar = vfbVar.a;
                gj5 gj5Var = vgbVar.U0;
                gj5Var.a.t(ue6.M0(z ? 2131744304 : 2131744305, null), false, true);
                gj5Var.invalidate();
                vgbVar.f(true, true);
                vgbVar.d0(true);
                vgbVar.J0.a(false, true);
                vgbVar.K0.b(true, true);
                vgbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ufb(vfb vfbVar, boolean z, Runnable runnable) {
        this.b = vfbVar;
        this.d = z;
        this.c = runnable;
    }
}
