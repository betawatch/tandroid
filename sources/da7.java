// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa7 b;

    public /* synthetic */ da7(sa7 sa7Var, byte b) {
        this.a = b;
        this.b = sa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                sa7Var.l();
                break;
            case 1:
                sa7Var.getClass();
                dva.f(false);
                dva dvaVar = sa7Var.i0;
                if (dvaVar != null) {
                    dvaVar.b(sa7Var.F);
                }
                ol.d3(new da7(sa7Var, b2));
                break;
            case 2:
                dva.f(false);
                dva dvaVar2 = sa7Var.i0;
                if (dvaVar2 != null) {
                    dvaVar2.b(sa7Var.F);
                }
                ol.d3(new da7(sa7Var, (byte) 3));
                break;
            default:
                sa7Var.k();
                break;
        }
    }
}
