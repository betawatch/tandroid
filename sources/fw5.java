// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw5 b;

    public /* synthetic */ fw5(iw5 iw5Var, byte b) {
        this.a = b;
        this.b = iw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iw5 iw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = iw5Var.A;
                if (e21Var != null) {
                    iw5Var.a.g(e21Var);
                    iw5Var.A = null;
                    break;
                }
                break;
            default:
                iw5Var.a(null, true, null);
                break;
        }
    }
}
