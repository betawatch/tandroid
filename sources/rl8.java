// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am8 b;

    public /* synthetic */ rl8(am8 am8Var, byte b) {
        this.a = b;
        this.b = am8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                fm8 fm8Var = am8Var.x;
                bm8 bm8Var = fm8Var.u1;
                if (bm8Var != null) {
                    gvb gvbVar = ((xub) bm8Var).d;
                    gvbVar.c1 = false;
                    gvbVar.U();
                }
                fm8Var.W0(false);
                fm8Var.L2 = true;
                fm8Var.o0.E(true);
                break;
            case 1:
                fm8 fm8Var2 = am8Var.x;
                fm8Var2.x3 = true;
                fm8Var2.setActive(false);
                break;
            case 2:
                fm8 fm8Var3 = am8Var.x;
                fm8Var3.x3 = true;
                fm8Var3.setActive(false);
                break;
            default:
                ((xub) am8Var.x.u1).g(false);
                break;
        }
    }
}
