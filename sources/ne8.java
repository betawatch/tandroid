// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ne8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we8 b;

    public /* synthetic */ ne8(we8 we8Var, byte b) {
        this.a = b;
        this.b = we8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                bf8 bf8Var = we8Var.x;
                xe8 xe8Var = bf8Var.u1;
                if (xe8Var != null) {
                    qkb qkbVar = ((hkb) xe8Var).d;
                    qkbVar.c1 = false;
                    qkbVar.U();
                }
                bf8Var.W0(false);
                bf8Var.L2 = true;
                bf8Var.o0.E(true);
                break;
            case 1:
                bf8 bf8Var2 = we8Var.x;
                bf8Var2.x3 = true;
                bf8Var2.setActive(false);
                break;
            case 2:
                bf8 bf8Var3 = we8Var.x;
                bf8Var3.x3 = true;
                bf8Var3.setActive(false);
                break;
            default:
                ((hkb) we8Var.x.u1).g(false);
                break;
        }
    }
}
