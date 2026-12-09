// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc4 b;

    public /* synthetic */ sc4(xc4 xc4Var, byte b) {
        this.a = b;
        this.b = xc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        xc4 xc4Var = this.b;
        switch (b) {
            case 0:
                xc4Var.U = false;
                xc4Var.T = true;
                xc4Var.g();
                break;
            default:
                xc4Var.post(new sc4(xc4Var, b2));
                break;
        }
    }
}
