// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ r54 c;

    public /* synthetic */ qa7(ye7 ye7Var, r54 r54Var, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = r54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r54 r54Var = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                zj6 zj6Var = r54Var.c;
                int m = zj6Var.m();
                for (int i = 0; i < m; i++) {
                    ye7Var.getNotificationCenter().k(50, Long.valueOf(zj6Var.j(i)), zj6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                zj6 zj6Var2 = r54Var.c;
                int m2 = zj6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ye7Var.getNotificationCenter().k(50, Long.valueOf(zj6Var2.j(i2)), zj6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                zj6 zj6Var3 = r54Var.c;
                if (!zj6Var3.i()) {
                    int m3 = zj6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ye7Var.getNotificationCenter().k(1, Long.valueOf(zj6Var3.j(i3)), zj6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
