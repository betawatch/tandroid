// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class r88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a98 b;

    public /* synthetic */ r88(a98 a98Var, byte b) {
        this.a = b;
        this.b = a98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                f98 f98Var = a98Var.x;
                b98 b98Var = f98Var.u1;
                if (b98Var != null) {
                    v9b v9bVar = ((n9b) b98Var).d;
                    v9bVar.c1 = false;
                    v9bVar.U();
                }
                f98Var.W0(false);
                f98Var.L2 = true;
                f98Var.o0.E(true);
                break;
            case 1:
                f98 f98Var2 = a98Var.x;
                f98Var2.x3 = true;
                f98Var2.setActive(false);
                break;
            case 2:
                f98 f98Var3 = a98Var.x;
                f98Var3.x3 = true;
                f98Var3.setActive(false);
                break;
            default:
                ((n9b) a98Var.x.u1).g(false);
                break;
        }
    }
}
