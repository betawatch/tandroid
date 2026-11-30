// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf9 b;

    public /* synthetic */ le9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                of9 of9Var = xf9Var.e;
                if (of9Var != null) {
                    of9Var.s(xf9Var.K);
                    break;
                }
                break;
            case 1:
                xf9Var.e.t(nf9.a);
                break;
            case 2:
                xf9Var.e.t(nf9.b);
                break;
            default:
                xf9Var.e.t(nf9.c);
                break;
        }
    }
}
