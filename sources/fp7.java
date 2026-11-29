// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class fp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op7 b;

    public /* synthetic */ fp7(op7 op7Var, byte b) {
        this.a = b;
        this.b = op7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        op7 op7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                op7Var.c();
                break;
            case 1:
                op7Var.getClass();
                op7Var.i = new fp7(op7Var, (byte) 2);
                break;
            default:
                op7Var.o();
                break;
        }
    }
}
