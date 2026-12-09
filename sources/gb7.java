// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb7 b;

    public /* synthetic */ gb7(hb7 hb7Var, byte b) {
        this.a = b;
        this.b = hb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hb7 hb7Var = this.b;
        switch (b) {
            case 0:
                if (hb7Var.W != -1) {
                    dv7.f(hb7Var.Y.d0.x).j(hb7Var.W);
                    hb7Var.W = -1;
                    break;
                }
                break;
            case 1:
                hb7Var.Y.i();
                break;
            default:
                if (hb7Var.W != -1) {
                    dv7.f(hb7Var.Y.d0.x).j(hb7Var.W);
                    hb7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
