// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class uu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv7 b;

    public /* synthetic */ uu7(dv7 dv7Var, byte b) {
        this.a = b;
        this.b = dv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                dv7Var.c();
                break;
            case 1:
                dv7Var.getClass();
                dv7Var.i = new uu7(dv7Var, (byte) 2);
                break;
            default:
                dv7Var.o();
                break;
        }
    }
}
