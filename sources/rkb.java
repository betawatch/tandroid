// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class rkb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ skb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rkb(skb skbVar, Runnable runnable, boolean z) {
        this.b = skbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        skb skbVar = this.b;
        switch (b) {
            case 0:
                skbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                rlb rlbVar = skbVar.a;
                wm5 wm5Var = rlbVar.X0;
                wm5Var.a.t(fj6.M0(z ? 2131744076 : 2131744077, null), false, true);
                wm5Var.invalidate();
                rlbVar.f(true, true);
                rlbVar.d0(true);
                rlbVar.M0.a(false, true);
                rlbVar.N0.b(true, true);
                rlbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ rkb(skb skbVar, boolean z, Runnable runnable) {
        this.b = skbVar;
        this.d = z;
        this.c = runnable;
    }
}
