// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class pc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ o64 c;

    public /* synthetic */ pc7(yg7 yg7Var, o64 o64Var, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = o64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o64 o64Var = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = o64Var.c;
                int m = zl6Var.m();
                for (int i = 0; i < m; i++) {
                    yg7Var.getNotificationCenter().k(50, Long.valueOf(zl6Var.j(i)), zl6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                zl6 zl6Var2 = o64Var.c;
                int m2 = zl6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    yg7Var.getNotificationCenter().k(50, Long.valueOf(zl6Var2.j(i2)), zl6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                zl6 zl6Var3 = o64Var.c;
                if (!zl6Var3.i()) {
                    int m3 = zl6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        yg7Var.getNotificationCenter().k(1, Long.valueOf(zl6Var3.j(i3)), zl6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
