// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw9 b;

    public /* synthetic */ pw9(sw9 sw9Var, byte b) {
        this.a = b;
        this.b = sw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sw9 sw9Var = this.b;
        switch (b) {
            case 0:
                if (sw9Var.W != 0) {
                    sw9Var.V = true;
                    break;
                }
                break;
            default:
                sw9Var.c();
                break;
        }
    }
}
