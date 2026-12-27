// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ hb4 c;

    public /* synthetic */ jl7(wp7 wp7Var, hb4 hb4Var, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = hb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hb4 hb4Var = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                dv6 dv6Var = hb4Var.c;
                int m = dv6Var.m();
                for (int i = 0; i < m; i++) {
                    wp7Var.getNotificationCenter().k(52, Long.valueOf(dv6Var.j(i)), dv6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                dv6 dv6Var2 = hb4Var.c;
                int m2 = dv6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    wp7Var.getNotificationCenter().k(52, Long.valueOf(dv6Var2.j(i2)), dv6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                dv6 dv6Var3 = hb4Var.c;
                if (!dv6Var3.i()) {
                    int m3 = dv6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        wp7Var.getNotificationCenter().k(1, Long.valueOf(dv6Var3.j(i3)), dv6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
