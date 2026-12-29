// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class bg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ t74 c;

    public /* synthetic */ bg7(mk7 mk7Var, t74 t74Var, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = t74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t74 t74Var = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                sp6 sp6Var = t74Var.c;
                int m = sp6Var.m();
                for (int i = 0; i < m; i++) {
                    mk7Var.getNotificationCenter().k(52, Long.valueOf(sp6Var.j(i)), sp6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                sp6 sp6Var2 = t74Var.c;
                int m2 = sp6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    mk7Var.getNotificationCenter().k(52, Long.valueOf(sp6Var2.j(i2)), sp6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                sp6 sp6Var3 = t74Var.c;
                if (!sp6Var3.i()) {
                    int m3 = sp6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        mk7Var.getNotificationCenter().k(1, Long.valueOf(sp6Var3.j(i3)), sp6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
