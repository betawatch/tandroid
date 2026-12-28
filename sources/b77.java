// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k77 b;

    public /* synthetic */ b77(k77 k77Var, byte b) {
        this.a = b;
        this.b = k77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k77 k77Var = this.b;
        switch (b) {
            case 0:
                k77Var.e();
                break;
            case 1:
                k77.k(k77Var.q, true, true);
                break;
            default:
                k77Var.e();
                break;
        }
    }
}
