// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb6 b;

    public /* synthetic */ tb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                xb6Var.b();
                break;
            default:
                xb6Var.c();
                break;
        }
    }
}
