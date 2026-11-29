// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg4 b;

    public /* synthetic */ jg4(lg4 lg4Var, byte b) {
        this.a = b;
        this.b = lg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lg4 lg4Var = this.b;
        switch (b) {
            case 0:
                lg4Var.d();
                break;
            case 1:
                lg4Var.a();
                break;
            default:
                lg4Var.b(lg4Var.E);
                break;
        }
    }
}
