// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg2 b;

    public /* synthetic */ pf2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                fg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                fg2Var.T1 = true;
                fg2Var.P0(true);
                fg2Var.S1 = false;
                break;
            default:
                yh1 yh1Var = (yh1) obj;
                if (fg2Var.getContext() != null) {
                    cw1 cw1Var = fg2Var.q1;
                    k86 k86Var = new k86(22, fg2Var.a, fg2Var.H0, fg2Var.getContext(), cw1Var);
                    k86Var.m1(yh1Var);
                    k86Var.l1(fg2Var.U1, true);
                    k86Var.n1(fg2Var.q1.a());
                    k86Var.H2 = new of2(fg2Var, (byte) 2);
                    k86Var.show();
                    break;
                }
                break;
        }
    }
}
