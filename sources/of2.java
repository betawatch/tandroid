// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;

    public /* synthetic */ of2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override // pic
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
                    i86 i86Var = new i86(22, eg2Var.a, eg2Var.H0, eg2Var.getContext(), bw1Var);
                    i86Var.m1(xh1Var);
                    i86Var.l1(eg2Var.U1, true);
                    i86Var.n1(eg2Var.q1.a());
                    i86Var.H2 = new nf2(eg2Var, (byte) 2);
                    i86Var.show();
                    break;
                }
                break;
        }
    }
}
