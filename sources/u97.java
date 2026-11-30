// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class u97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ v44 c;

    public /* synthetic */ u97(ce7 ce7Var, v44 v44Var, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = v44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v44 v44Var = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ej6 ej6Var = v44Var.c;
                int m = ej6Var.m();
                for (int i = 0; i < m; i++) {
                    ce7Var.getNotificationCenter().k(50, Long.valueOf(ej6Var.j(i)), ej6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                ej6 ej6Var2 = v44Var.c;
                int m2 = ej6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ce7Var.getNotificationCenter().k(50, Long.valueOf(ej6Var2.j(i2)), ej6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                ej6 ej6Var3 = v44Var.c;
                if (!ej6Var3.i()) {
                    int m3 = ej6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ce7Var.getNotificationCenter().k(1, Long.valueOf(ej6Var3.j(i3)), ej6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
