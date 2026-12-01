// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke2 implements ed, rf7, pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;

    public /* synthetic */ ke2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override // rf7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 2:
                te2Var.q0(false);
                return true;
            case 3:
                te2Var.q0(false);
                return true;
            default:
                return te2Var.n0(tL_error);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                te2Var.o0(true);
                break;
            case 1:
                te2 te2Var2 = this.b;
                te2Var2.q0(true);
                me2 me2Var = new me2(te2Var2, b2);
                if (!te2Var2.L && !te2Var2.M) {
                    te2Var2.getMessagesController().k(te2Var2.x.id, te2Var2.w, te2Var2.Z0, te2Var2, true, me2Var, new ke2(te2Var2, (byte) 3));
                    break;
                } else {
                    te2Var2.getMessagesController().d5(te2Var2.x.id, te2Var2.w, te2Var2.L ? te2Var2.N : te2.e0(false), te2Var2.T, false, te2Var2, te2Var2.a1, te2Var2.L, te2Var2.Z0, me2Var, new ke2(te2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                te2Var.getClass();
                te2Var.presentFragment(new ucc(6, null));
                break;
            case 4:
                te2Var.finishFragment();
                break;
            case 5:
                te2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                r82 r82Var = new r82(te2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = r82Var;
                te2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // pi7
    public final void run(long j) {
        this.b.m0(j);
    }
}
