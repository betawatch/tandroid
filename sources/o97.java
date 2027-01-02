// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ c44 c;

    public /* synthetic */ o97(rd7 rd7Var, c44 c44Var, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = c44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c44 c44Var = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                xj6 xj6Var = (xj6) c44Var.d;
                int m = xj6Var.m();
                for (int i = 0; i < m; i++) {
                    rd7Var.getNotificationCenter().k(52, Long.valueOf(xj6Var.j(i)), xj6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                xj6 xj6Var2 = (xj6) c44Var.d;
                int m2 = xj6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    rd7Var.getNotificationCenter().k(52, Long.valueOf(xj6Var2.j(i2)), xj6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                xj6 xj6Var3 = (xj6) c44Var.d;
                if (!xj6Var3.i()) {
                    int m3 = xj6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        rd7Var.getNotificationCenter().k(1, Long.valueOf(xj6Var3.j(i3)), xj6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
