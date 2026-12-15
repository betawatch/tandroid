// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mkb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nkb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ mkb(nkb nkbVar, Runnable runnable, boolean z) {
        this.b = nkbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                nkbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                nlb nlbVar = nkbVar.a;
                om5 om5Var = nlbVar.U0;
                om5Var.a.t(fi6.M0(z ? 2131744217 : 2131744218, null), false, true);
                om5Var.invalidate();
                nlbVar.f(true, true);
                nlbVar.d0(true);
                nlbVar.J0.a(false, true);
                nlbVar.K0.b(true, true);
                nlbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ mkb(nkb nkbVar, boolean z, Runnable runnable) {
        this.b = nkbVar;
        this.d = z;
        this.c = runnable;
    }
}
