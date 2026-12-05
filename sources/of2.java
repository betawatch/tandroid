// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;

    public /* synthetic */ of2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                eg2Var.T1 = true;
                eg2Var.P0(true);
                eg2Var.S1 = false;
                break;
            default:
                xh1 xh1Var = (xh1) obj;
                if (eg2Var.getContext() != null) {
                    bw1 bw1Var = eg2Var.q1;
                    u86 u86Var = new u86(22, eg2Var.a, eg2Var.H0, eg2Var.getContext(), bw1Var);
                    u86Var.m1(xh1Var);
                    u86Var.l1(eg2Var.U1, true);
                    u86Var.n1(eg2Var.q1.a());
                    u86Var.H2 = new nf2(eg2Var, (byte) 2);
                    u86Var.show();
                    break;
                }
                break;
        }
    }
}
