// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                xe8 xe8Var = bf8Var.r1;
                if (xe8Var != null) {
                    gmb gmbVar = ((xlb) xe8Var).d;
                    gmbVar.Z0 = false;
                    gmbVar.U();
                }
                bf8Var.W0(false);
                bf8Var.I2 = true;
                bf8Var.l0.E(true);
                break;
            case 1:
                bf8 bf8Var2 = we8Var.x;
                bf8Var2.u3 = true;
                bf8Var2.setActive(false);
                break;
            case 2:
                bf8 bf8Var3 = we8Var.x;
                bf8Var3.u3 = true;
                bf8Var3.setActive(false);
                break;
            default:
                ((xlb) we8Var.x.r1).g(false);
                break;
        }
    }
}
