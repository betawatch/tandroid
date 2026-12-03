// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj0 b;

    public /* synthetic */ qj0(zj0 zj0Var, byte b) {
        this.a = b;
        this.b = zj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj0 zj0Var = this.b;
        switch (b) {
            case 0:
                kk0 kk0Var = zj0Var.m0;
                vzd vzdVar = kk0Var.c;
                if (vzdVar == null) {
                    vzdVar = new hk0();
                    kk0Var.c = vzdVar;
                }
                vzdVar.b();
                break;
            default:
                zj0Var.m0.u = false;
                break;
        }
    }
}
