// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class te2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze2 b;

    public /* synthetic */ te2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                xw7.f(ze2Var.C.a).k(xw7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ze2Var.E = false;
                ze2Var.d();
                xw7.f(ze2Var.C.a).k(xw7.D2, new Object[0]);
                break;
            case 2:
            default:
                ze2Var.e();
                break;
        }
    }
}
