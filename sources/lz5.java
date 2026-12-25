// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class lz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ lz5(nz5 nz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = nz5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        nz5 nz5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                nz5Var.h.u.remove(nz5Var.a.e);
                cn.g3(new lz5(nz5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                gz5 gz5Var = nz5Var.a;
                if (!booleanValue) {
                    v28.f(gz5Var.o).k(v28.b2, gz5Var.e, 2);
                    break;
                } else {
                    v28.f(gz5Var.o).k(v28.a2, gz5Var.e, gz5Var.p);
                    break;
                }
        }
    }
}
