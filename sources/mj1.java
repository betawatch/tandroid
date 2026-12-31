// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk1 b;

    public /* synthetic */ mj1(gk1 gk1Var, byte b) {
        this.a = b;
        this.b = gk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                j4h.u(gk1Var.getContext(), rf6.M0(2131748005, null));
                break;
            case 1:
                j4h.u(gk1Var.getContext(), rf6.M0(2131747971, null));
                break;
            case 2:
                pgf pgfVar = gk1Var.a1;
                if (pgfVar != null) {
                    boolean z = gk1Var.i0;
                    pgfVar.j3.O((gk1Var.U0 != -1) == gk1Var.d1.a());
                    if (z && gk1Var.U0 != -1) {
                        gk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                int i = gk1Var.r0;
                pm.r(gk1Var.v1);
                if (gk1Var.m1 != gk1Var.n1) {
                    g3e g3eVar = new g3e();
                    g3eVar.channel = gg7.w1(i).j1(-gk1Var.s0);
                    g3eVar.restricted = gk1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(g3eVar, new qj1(gk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 4:
                gk1Var.n1 = gk1Var.m1;
                break;
            case 5:
                gk1Var.b1.setVisibility(8);
                break;
            case 6:
                gk1Var.M0.setLoading(false);
                break;
            default:
                gk1Var.b1.setVisibility(8);
                break;
        }
    }
}
