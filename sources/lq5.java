// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ lq5(nq5 nq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = nq5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        nq5 nq5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                nq5Var.h.u.remove(nq5Var.a.e);
                pm.h3(new lq5(nq5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                gq5 gq5Var = nq5Var.a;
                if (!booleanValue) {
                    ws7.f(gq5Var.o).k(ws7.b2, gq5Var.e, 2);
                    break;
                } else {
                    ws7.f(gq5Var.o).k(ws7.a2, gq5Var.e, gq5Var.p);
                    break;
                }
        }
    }
}
