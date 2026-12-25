// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ql7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ mb4 c;

    public /* synthetic */ ql7(cq7 cq7Var, mb4 mb4Var, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = mb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mb4 mb4Var = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                jv6 jv6Var = mb4Var.c;
                int m = jv6Var.m();
                for (int i = 0; i < m; i++) {
                    cq7Var.getNotificationCenter().k(52, Long.valueOf(jv6Var.j(i)), jv6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                jv6 jv6Var2 = mb4Var.c;
                int m2 = jv6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    cq7Var.getNotificationCenter().k(52, Long.valueOf(jv6Var2.j(i2)), jv6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                jv6 jv6Var3 = mb4Var.c;
                if (!jv6Var3.i()) {
                    int m3 = jv6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        cq7Var.getNotificationCenter().k(1, Long.valueOf(jv6Var3.j(i3)), jv6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
