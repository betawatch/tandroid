// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ndb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ odb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ndb(odb odbVar, Runnable runnable, boolean z) {
        this.b = odbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                odbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                neb nebVar = odbVar.a;
                sj5 sj5Var = nebVar.X0;
                sj5Var.a.t(rf6.M0(z ? 2131744074 : 2131744075, null), false, true);
                sj5Var.invalidate();
                nebVar.f(true, true);
                nebVar.d0(true);
                nebVar.M0.a(false, true);
                nebVar.N0.b(true, true);
                nebVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ndb(odb odbVar, boolean z, Runnable runnable) {
        this.b = odbVar;
        this.d = z;
        this.c = runnable;
    }
}
