// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf2 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg2 b;

    public /* synthetic */ tf2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                hg2Var.X1 = (ahd) obj;
                hg2Var.W1 = true;
                hg2Var.Q0(true);
                hg2Var.V1 = false;
                break;
            default:
                ji1 ji1Var = (ji1) obj;
                if (hg2Var.getContext() != null) {
                    yv1 yv1Var = hg2Var.t1;
                    gb6 gb6Var = new gb6(22, hg2Var.a, hg2Var.K0, hg2Var.getContext(), yv1Var);
                    gb6Var.n1(ji1Var);
                    gb6Var.m1(hg2Var.X1, true);
                    gb6Var.o1(hg2Var.t1.a());
                    gb6Var.K2 = new sf2(hg2Var, (byte) 2);
                    gb6Var.show();
                    break;
                }
                break;
        }
    }
}
