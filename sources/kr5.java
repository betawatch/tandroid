// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class kr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ kr5(mr5 mr5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = mr5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        mr5 mr5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                mr5Var.h.u.remove(mr5Var.a.e);
                ul.e3(new kr5(mr5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                fr5 fr5Var = mr5Var.a;
                if (!booleanValue) {
                    yt7.f(fr5Var.o).k(yt7.b2, fr5Var.e, 2);
                    break;
                } else {
                    yt7.f(fr5Var.o).k(yt7.a2, fr5Var.e, fr5Var.p);
                    break;
                }
        }
    }
}
