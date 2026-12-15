// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob7 b;

    public /* synthetic */ nb7(ob7 ob7Var, byte b) {
        this.a = b;
        this.b = ob7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob7 ob7Var = this.b;
        switch (b) {
            case 0:
                if (ob7Var.W != -1) {
                    ov7.f(ob7Var.Y.d0.x).j(ob7Var.W);
                    ob7Var.W = -1;
                    break;
                }
                break;
            case 1:
                ob7Var.Y.i();
                break;
            default:
                if (ob7Var.W != -1) {
                    ov7.f(ob7Var.Y.d0.x).j(ob7Var.W);
                    ob7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
