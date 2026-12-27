// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an8 b;

    public /* synthetic */ rm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                fn8 fn8Var = an8Var.x;
                bn8 bn8Var = fn8Var.u1;
                if (bn8Var != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.c1 = false;
                    ewbVar.U();
                }
                fn8Var.W0(false);
                fn8Var.L2 = true;
                fn8Var.o0.E(true);
                break;
            case 1:
                fn8 fn8Var2 = an8Var.x;
                fn8Var2.x3 = true;
                fn8Var2.setActive(false);
                break;
            case 2:
                fn8 fn8Var3 = an8Var.x;
                fn8Var3.x3 = true;
                fn8Var3.setActive(false);
                break;
            default:
                ((vvb) an8Var.x.u1).g(false);
                break;
        }
    }
}
