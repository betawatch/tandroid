// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc9 b;

    public /* synthetic */ rc9(xc9 xc9Var, byte b) {
        this.a = b;
        this.b = xc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                wc9 wc9Var = xc9Var.a;
                if (wc9Var != null) {
                    wc9Var.u();
                    break;
                }
                break;
            case 1:
                xc9Var.c.a(xc9Var.r);
                vc9 vc9Var = xc9Var.d;
                vc9Var.getClass();
                vc9Var.postRunnable(new uc9(vc9Var, (byte) 1));
                xc9Var.d = null;
                break;
            default:
                xc9Var.c.q(xc9Var.y);
                break;
        }
    }
}
