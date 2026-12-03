// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class pd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ p64 c;

    public /* synthetic */ pd7(ah7 ah7Var, p64 p64Var, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = p64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p64 p64Var = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = p64Var.c;
                int m = bm6Var.m();
                for (int i = 0; i < m; i++) {
                    ah7Var.getNotificationCenter().k(50, Long.valueOf(bm6Var.j(i)), bm6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                bm6 bm6Var2 = p64Var.c;
                int m2 = bm6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ah7Var.getNotificationCenter().k(50, Long.valueOf(bm6Var2.j(i2)), bm6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                bm6 bm6Var3 = p64Var.c;
                if (!bm6Var3.i()) {
                    int m3 = bm6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ah7Var.getNotificationCenter().k(1, Long.valueOf(bm6Var3.j(i3)), bm6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
