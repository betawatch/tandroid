// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k29 b;

    public /* synthetic */ a29(k29 k29Var, byte b) {
        this.a = b;
        this.b = k29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                k29Var.c();
                break;
            case 1:
                k29Var.d();
                break;
            case 2:
                k29Var.g(false);
                break;
            default:
                k29Var.e();
                break;
        }
    }
}
