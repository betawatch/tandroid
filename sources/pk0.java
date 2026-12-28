// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ zk0 d;

    public /* synthetic */ pk0(zk0 zk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = zk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        zk0 zk0Var = this.d;
        switch (b) {
            case 0:
                kl0 kl0Var = zk0Var.p0;
                yrg yrgVar = kl0Var.c;
                if (yrgVar == null) {
                    yrgVar = new hl0();
                    kl0Var.c = yrgVar;
                }
                yrgVar.a(i, charSequence);
                break;
            default:
                zk0Var.U(i, charSequence);
                break;
        }
    }
}
