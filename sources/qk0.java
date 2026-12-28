// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk0 b;

    public /* synthetic */ qk0(zk0 zk0Var, byte b) {
        this.a = b;
        this.b = zk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zk0 zk0Var = this.b;
        switch (b) {
            case 0:
                kl0 kl0Var = zk0Var.p0;
                yrg yrgVar = kl0Var.c;
                if (yrgVar == null) {
                    yrgVar = new hl0();
                    kl0Var.c = yrgVar;
                }
                yrgVar.b();
                break;
            default:
                zk0Var.p0.u = false;
                break;
        }
    }
}
