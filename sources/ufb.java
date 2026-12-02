// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                gj5Var.a.t(ue6.M0(z ? 2131744301 : 2131744302, null), false, true);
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
