// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc b;

    public /* synthetic */ hc(kc kcVar, byte b) {
        this.a = b;
        this.b = kcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc kcVar = this.b;
        switch (b) {
            case 0:
                kcVar.V0();
                break;
            default:
                px3 px3Var = kcVar.f2;
                px3Var.d.requestFocus();
                nm.J3(px3Var.d);
                break;
        }
    }
}
