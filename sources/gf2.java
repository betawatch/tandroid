// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf2 implements vd, ji7, gl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf2 b;

    public /* synthetic */ gf2(pf2 pf2Var, byte b) {
        this.a = b;
        this.b = pf2Var;
    }

    @Override // ji7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        pf2 pf2Var = this.b;
        switch (b) {
            case 2:
                pf2Var.q0(false);
                return true;
            case 3:
                pf2Var.q0(false);
                return true;
            default:
                return pf2Var.n0(tL_error);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        pf2 pf2Var = this.b;
        switch (b) {
            case 0:
                pf2Var.o0(true);
                break;
            case 1:
                pf2 pf2Var2 = this.b;
                pf2Var2.q0(true);
                if2 if2Var = new if2(pf2Var2, b2);
                if (!pf2Var2.L && !pf2Var2.M) {
                    pf2Var2.getMessagesController().k(pf2Var2.x.id, pf2Var2.w, pf2Var2.Z0, pf2Var2, true, if2Var, new gf2(pf2Var2, (byte) 3));
                    break;
                } else {
                    pf2Var2.getMessagesController().e5(pf2Var2.x.id, pf2Var2.w, pf2Var2.L ? pf2Var2.N : pf2.e0(false), pf2Var2.T, false, pf2Var2, pf2Var2.a1, pf2Var2.L, pf2Var2.Z0, if2Var, new gf2(pf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                pf2Var.getClass();
                pf2Var.presentFragment(new fgc(6, null));
                break;
            case 4:
                pf2Var.finishFragment();
                break;
            case 5:
                pf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                n92 n92Var = new n92(pf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = n92Var;
                pf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // gl7
    public final void run(long j) {
        this.b.m0(j);
    }
}
