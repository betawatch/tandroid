// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj7 b;

    public /* synthetic */ bj7(qj7 qj7Var, byte b) {
        this.a = b;
        this.b = qj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        qj7 qj7Var = this.b;
        switch (b) {
            case 0:
                qj7Var.l();
                break;
            case 1:
                qj7Var.getClass();
                y7b.f(false);
                y7b y7bVar = qj7Var.l0;
                if (y7bVar != null) {
                    y7bVar.b(qj7Var.I);
                }
                cn.g3(new bj7(qj7Var, b2));
                break;
            case 2:
                y7b.f(false);
                y7b y7bVar2 = qj7Var.l0;
                if (y7bVar2 != null) {
                    y7bVar2.b(qj7Var.I);
                }
                cn.g3(new bj7(qj7Var, (byte) 3));
                break;
            default:
                qj7Var.k();
                break;
        }
    }
}
