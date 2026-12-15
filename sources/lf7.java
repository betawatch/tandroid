// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ l74 c;

    public /* synthetic */ lf7(lj7 lj7Var, l74 l74Var, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = l74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l74 l74Var = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                to6 to6Var = l74Var.c;
                int m = to6Var.m();
                for (int i = 0; i < m; i++) {
                    lj7Var.getNotificationCenter().k(52, Long.valueOf(to6Var.j(i)), to6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                to6 to6Var2 = l74Var.c;
                int m2 = to6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    lj7Var.getNotificationCenter().k(52, Long.valueOf(to6Var2.j(i2)), to6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                to6 to6Var3 = l74Var.c;
                if (!to6Var3.i()) {
                    int m3 = to6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        lj7Var.getNotificationCenter().k(1, Long.valueOf(to6Var3.j(i3)), to6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
