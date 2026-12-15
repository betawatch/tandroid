// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class if7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ j74 c;

    public /* synthetic */ if7(ij7 ij7Var, j74 j74Var, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j74 j74Var = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ro6 ro6Var = j74Var.c;
                int m = ro6Var.m();
                for (int i = 0; i < m; i++) {
                    ij7Var.getNotificationCenter().k(52, Long.valueOf(ro6Var.j(i)), ro6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                ro6 ro6Var2 = j74Var.c;
                int m2 = ro6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ij7Var.getNotificationCenter().k(52, Long.valueOf(ro6Var2.j(i2)), ro6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                ro6 ro6Var3 = j74Var.c;
                if (!ro6Var3.i()) {
                    int m3 = ro6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ij7Var.getNotificationCenter().k(1, Long.valueOf(ro6Var3.j(i3)), ro6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
