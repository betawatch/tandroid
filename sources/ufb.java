// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
