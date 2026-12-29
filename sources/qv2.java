// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw2 b;

    public /* synthetic */ qv2(cw2 cw2Var, byte b) {
        this.a = b;
        this.b = cw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cw2 cw2Var = this.b;
        switch (b) {
            case 0:
                cw2Var.m0();
                break;
            case 1:
                if (cw2Var.N) {
                    cw2Var.d.d.requestFocus();
                    nm.J3(cw2Var.d.d);
                    break;
                }
                break;
            default:
                cw2Var.presentFragment(yv1.ra(cw2Var.L), true);
                break;
        }
    }
}
