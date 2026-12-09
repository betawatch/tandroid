// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti4 b;

    public /* synthetic */ ri4(ti4 ti4Var, byte b) {
        this.a = b;
        this.b = ti4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti4 ti4Var = this.b;
        switch (b) {
            case 0:
                ti4Var.d();
                break;
            case 1:
                ti4Var.a();
                break;
            default:
                ti4Var.b(ti4Var.E);
                break;
        }
    }
}
