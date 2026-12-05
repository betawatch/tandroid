// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ dr5(fr5 fr5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = fr5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        fr5 fr5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                fr5Var.h.u.remove(fr5Var.a.e);
                pl.e3(new dr5(fr5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                yq5 yq5Var = fr5Var.a;
                if (!booleanValue) {
                    rt7.f(yq5Var.o).k(rt7.b2, yq5Var.e, 2);
                    break;
                } else {
                    rt7.f(yq5Var.o).k(rt7.a2, yq5Var.e, yq5Var.p);
                    break;
                }
        }
    }
}
