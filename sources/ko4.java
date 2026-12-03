// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ko4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro4 b;

    public /* synthetic */ ko4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                ro4Var.t();
                if (ro4Var.b.g()) {
                    pl.f3(this, 500L);
                    break;
                }
                break;
            default:
                if (!ro4Var.b.D()) {
                    ro4Var.x = false;
                    ro4Var.q(false);
                    ro4Var.z = false;
                    break;
                } else {
                    pl.f3(this, 1500L);
                    break;
                }
        }
    }
}
