// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl7 b;

    public /* synthetic */ pf(dl7 dl7Var, byte b) {
        this.a = b;
        this.b = dl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dl7 dl7Var = this.b;
        switch (b) {
            case 0:
                dl7Var.g(false);
                break;
            case 1:
                dl7Var.g(false);
                break;
            default:
                dl7Var.g(true);
                break;
        }
    }
}
