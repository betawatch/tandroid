// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la9 b;

    public /* synthetic */ ba9(la9 la9Var, byte b) {
        this.a = b;
        this.b = la9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        la9 la9Var = this.b;
        switch (b) {
            case 0:
                la9Var.c();
                break;
            case 1:
                la9Var.d();
                break;
            case 2:
                la9Var.g(false);
                break;
            default:
                la9Var.e();
                break;
        }
    }
}
