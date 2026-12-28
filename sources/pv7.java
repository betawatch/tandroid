// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv7 b;

    public /* synthetic */ pv7(yv7 yv7Var, byte b) {
        this.a = b;
        this.b = yv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                yv7Var.c();
                break;
            case 1:
                yv7Var.getClass();
                yv7Var.i = new pv7(yv7Var, (byte) 2);
                break;
            default:
                yv7Var.o();
                break;
        }
    }
}
