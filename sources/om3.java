// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm3 b;

    public /* synthetic */ om3(tm3 tm3Var, byte b) {
        this.a = b;
        this.b = tm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tm3 tm3Var = this.b;
        switch (b) {
            case 0:
                tm3Var.X(false);
                break;
            default:
                tm3Var.O(true);
                break;
        }
    }
}
