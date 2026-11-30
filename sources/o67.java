// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p67 b;

    public /* synthetic */ o67(p67 p67Var, byte b) {
        this.a = b;
        this.b = p67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p67 p67Var = this.b;
        switch (b) {
            case 0:
                if (p67Var.W != -1) {
                    ep7.f(p67Var.Y.d0.x).j(p67Var.W);
                    p67Var.W = -1;
                    break;
                }
                break;
            case 1:
                p67Var.Y.i();
                break;
            default:
                if (p67Var.W != -1) {
                    ep7.f(p67Var.Y.d0.x).j(p67Var.W);
                    p67Var.W = -1;
                    break;
                }
                break;
        }
    }
}
