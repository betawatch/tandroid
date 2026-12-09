// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po7 b;

    public /* synthetic */ ho7(po7 po7Var, byte b) {
        this.a = b;
        this.b = po7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po7 po7Var = this.b;
        switch (b) {
            case 0:
                po7Var.dismiss();
                break;
            case 1:
                po7Var.W0(true, false);
                break;
            default:
                po7Var.W0(true, false);
                break;
        }
    }
}
