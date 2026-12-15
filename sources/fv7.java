// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov7 b;

    public /* synthetic */ fv7(ov7 ov7Var, byte b) {
        this.a = b;
        this.b = ov7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ov7Var.c();
                break;
            case 1:
                ov7Var.getClass();
                ov7Var.i = new fv7(ov7Var, (byte) 2);
                break;
            default:
                ov7Var.o();
                break;
        }
    }
}
