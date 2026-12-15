// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc7 b;

    public /* synthetic */ ic7(yc7 yc7Var, byte b) {
        this.a = b;
        this.b = yc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        yc7 yc7Var = this.b;
        switch (b) {
            case 0:
                yc7Var.l();
                break;
            case 1:
                yc7Var.getClass();
                yya.f(false);
                yya yyaVar = yc7Var.i0;
                if (yyaVar != null) {
                    yyaVar.b(yc7Var.F);
                }
                bm.f3(new ic7(yc7Var, b2));
                break;
            case 2:
                yya.f(false);
                yya yyaVar2 = yc7Var.i0;
                if (yyaVar2 != null) {
                    yyaVar2.b(yc7Var.F);
                }
                bm.f3(new ic7(yc7Var, (byte) 3));
                break;
            default:
                yc7Var.k();
                break;
        }
    }
}
