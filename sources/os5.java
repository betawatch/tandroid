// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class os5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ os5(qs5 qs5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = qs5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        qs5 qs5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                qs5Var.h.u.remove(qs5Var.a.e);
                bm.f3(new os5(qs5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                js5 js5Var = qs5Var.a;
                if (!booleanValue) {
                    dv7.f(js5Var.o).k(dv7.b2, js5Var.e, 2);
                    break;
                } else {
                    dv7.f(js5Var.o).k(dv7.a2, js5Var.e, js5Var.p);
                    break;
                }
        }
    }
}
