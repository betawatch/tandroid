// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne2 implements fe, ke7, ih7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we2 b;

    public /* synthetic */ ne2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override // ke7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 2:
                we2Var.q0(false);
                return true;
            case 3:
                we2Var.q0(false);
                return true;
            default:
                return we2Var.n0(tL_error);
        }
    }

    @Override // ih7
    public final void run(long j) {
        this.b.m0(j);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.o0(true);
                break;
            case 1:
                we2 we2Var2 = this.b;
                we2Var2.q0(true);
                pe2 pe2Var = new pe2(we2Var2, b2);
                if (!we2Var2.L && !we2Var2.M) {
                    we2Var2.getMessagesController().k(we2Var2.x.id, we2Var2.w, we2Var2.Z0, we2Var2, true, pe2Var, new ne2(we2Var2, (byte) 3));
                    break;
                } else {
                    we2Var2.getMessagesController().e5(we2Var2.x.id, we2Var2.w, we2Var2.L ? we2Var2.N : we2.e0(false), we2Var2.T, false, we2Var2, we2Var2.a1, we2Var2.L, we2Var2.Z0, pe2Var, new ne2(we2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                we2Var.getClass();
                we2Var.presentFragment(new rac(6, null));
                break;
            case 4:
                we2Var.finishFragment();
                break;
            case 5:
                we2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                t82 t82Var = new t82(we2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = t82Var;
                we2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
