// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class np9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qp9 b;

    public /* synthetic */ np9(qp9 qp9Var, byte b) {
        this.a = b;
        this.b = qp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qp9 qp9Var = this.b;
        switch (b) {
            case 0:
                qp9Var.g(false);
                break;
            default:
                op7.f(qp9Var.c).k(op7.h5, new Object[0]);
                break;
        }
    }
}
