// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo7 b;

    public /* synthetic */ ro7(yo7 yo7Var, byte b) {
        this.a = b;
        this.b = yo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yo7 yo7Var = this.b;
        switch (b) {
            case 0:
                yo7Var.dismiss();
                break;
            case 1:
                yo7Var.W0(true, false);
                break;
            default:
                yo7Var.W0(true, false);
                break;
        }
    }
}
