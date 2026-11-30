// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc9 b;

    public /* synthetic */ sc9(tc9 tc9Var, byte b) {
        this.a = b;
        this.b = tc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc9 tc9Var = this.b;
        switch (b) {
            case 0:
                vc9 vc9Var = tc9Var.b.d;
                if (vc9Var != null) {
                    vc9Var.postRunnable(vc9Var.x);
                    break;
                }
                break;
            case 1:
                vc9 vc9Var2 = tc9Var.b.d;
                if (vc9Var2 != null) {
                    vc9Var2.postRunnable(vc9Var2.x);
                    break;
                }
                break;
            default:
                xc9 xc9Var = tc9Var.b;
                vc9 vc9Var3 = xc9Var.d;
                vc9Var3.getClass();
                vc9Var3.postRunnable(new uc9(vc9Var3, (byte) 1));
                xc9Var.d = null;
                break;
        }
    }
}
