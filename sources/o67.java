// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x67 b;

    public /* synthetic */ o67(x67 x67Var, byte b) {
        this.a = b;
        this.b = x67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x67 x67Var = this.b;
        switch (b) {
            case 0:
                x67Var.e();
                break;
            case 1:
                x67.k(x67Var.q, true, true);
                break;
            default:
                x67Var.e();
                break;
        }
    }
}
