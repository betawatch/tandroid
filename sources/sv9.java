// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv9 b;

    public /* synthetic */ sv9(vv9 vv9Var, byte b) {
        this.a = b;
        this.b = vv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv9 vv9Var = this.b;
        switch (b) {
            case 0:
                if (vv9Var.W != 0) {
                    vv9Var.V = true;
                    break;
                }
                break;
            default:
                vv9Var.c();
                break;
        }
    }
}
