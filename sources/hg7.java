// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ j74 c;

    public /* synthetic */ hg7(pk7 pk7Var, j74 j74Var, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j74 j74Var = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                kp6 kp6Var = j74Var.c;
                int m = kp6Var.m();
                for (int i = 0; i < m; i++) {
                    pk7Var.getNotificationCenter().k(52, Long.valueOf(kp6Var.j(i)), kp6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                kp6 kp6Var2 = j74Var.c;
                int m2 = kp6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    pk7Var.getNotificationCenter().k(52, Long.valueOf(kp6Var2.j(i2)), kp6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                kp6 kp6Var3 = j74Var.c;
                if (!kp6Var3.i()) {
                    int m3 = kp6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        pk7Var.getNotificationCenter().k(1, Long.valueOf(kp6Var3.j(i3)), kp6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
