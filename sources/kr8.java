// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr8 b;

    public /* synthetic */ kr8(nr8 nr8Var, byte b) {
        this.a = b;
        this.b = nr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr8 nr8Var = this.b;
        switch (b) {
            case 0:
                nr8Var.a(true);
                break;
            default:
                nr8Var.d();
                break;
        }
    }
}
