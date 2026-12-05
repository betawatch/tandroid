// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class cr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr5 b;

    public /* synthetic */ cr5(fr5 fr5Var, byte b) {
        this.a = b;
        this.b = fr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fr5 fr5Var = this.b;
        switch (b) {
            case 0:
                kr5 kr5Var = fr5Var.h;
                ThreadLocal threadLocal = kr5.I;
                kr5Var.R(true);
                break;
            case 1:
                fr5Var.h.u.remove(fr5Var.a.e);
                pl.e3(new cr5(fr5Var, (byte) 3));
                break;
            case 2:
                kr5 kr5Var2 = fr5Var.h;
                ThreadLocal threadLocal2 = kr5.I;
                kr5Var2.R(true);
                break;
            default:
                yq5 yq5Var = fr5Var.a;
                rt7.f(yq5Var.o).k(rt7.b2, yq5Var.e, 1);
                break;
        }
    }
}
