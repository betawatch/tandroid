// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k62 b;

    public /* synthetic */ i62(k62 k62Var, byte b) {
        this.a = b;
        this.b = k62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k62 k62Var = this.b;
        switch (b) {
            case 0:
                if (k62Var.f != null) {
                    k62Var.w = bxb.k(new StringBuilder("+"), k62Var.f.phone, an8.g());
                    k62Var.s = k62Var.f;
                    cn.g3(new i62(k62Var, (byte) 1));
                    break;
                }
                break;
            default:
                k62Var.c.l(k62Var.w, false);
                break;
        }
    }
}
