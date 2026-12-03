// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi9 b;

    public /* synthetic */ mh9(yi9 yi9Var, byte b) {
        this.a = b;
        this.b = yi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                pi9 pi9Var = yi9Var.e;
                if (pi9Var != null) {
                    pi9Var.s(yi9Var.K);
                    break;
                }
                break;
            case 1:
                yi9Var.e.t(oi9.a);
                break;
            case 2:
                yi9Var.e.t(oi9.b);
                break;
            default:
                yi9Var.e.t(oi9.c);
                break;
        }
    }
}
