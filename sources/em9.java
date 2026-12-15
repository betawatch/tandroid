// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im9 b;

    public /* synthetic */ em9(im9 im9Var, byte b) {
        this.a = b;
        this.b = im9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im9 im9Var = this.b;
        switch (b) {
            case 0:
                am9 am9Var = im9Var.c;
                if (!am9Var.k.isEmpty()) {
                    am9Var.k.clear();
                    am9Var.r();
                    break;
                }
                break;
            case 1:
                am9 am9Var2 = im9Var.c;
                if (!am9Var2.l.isEmpty()) {
                    am9Var2.l.clear();
                    am9Var2.r();
                    break;
                }
                break;
            case 2:
                am9 am9Var3 = im9Var.c;
                if (!am9Var3.m.isEmpty()) {
                    am9Var3.m.clear();
                    am9Var3.r();
                    break;
                }
                break;
            case 3:
                im9Var.c.w(zl9.b);
                break;
            case 4:
                im9Var.c.w(zl9.d);
                break;
            default:
                im9Var.c.w(zl9.e);
                break;
        }
    }
}
