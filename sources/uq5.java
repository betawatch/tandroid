// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class uq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ uq5(wq5 wq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = wq5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        wq5 wq5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                wq5Var.h.u.remove(wq5Var.a.e);
                ol.d3(new uq5(wq5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                pq5 pq5Var = wq5Var.a;
                if (!booleanValue) {
                    ds7.f(pq5Var.o).k(ds7.Z1, pq5Var.e, 2);
                    break;
                } else {
                    ds7.f(pq5Var.o).k(ds7.Y1, pq5Var.e, pq5Var.p);
                    break;
                }
        }
    }
}
