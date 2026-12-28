// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf2 implements re, ti7, rl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf2 b;

    public /* synthetic */ cf2(lf2 lf2Var, byte b) {
        this.a = b;
        this.b = lf2Var;
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        lf2 lf2Var = this.b;
        switch (b) {
            case 2:
                lf2Var.y0(false);
                return true;
            case 3:
                lf2Var.y0(false);
                return true;
            default:
                return lf2Var.v0(tL_error);
        }
    }

    @Override // rl7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.w0(true);
                break;
            case 1:
                lf2 lf2Var2 = this.b;
                lf2Var2.y0(true);
                ef2 ef2Var = new ef2(lf2Var2, b2);
                if (!lf2Var2.O && !lf2Var2.P) {
                    lf2Var2.getMessagesController().k(lf2Var2.x.id, lf2Var2.w, lf2Var2.c1, lf2Var2, true, ef2Var, new cf2(lf2Var2, (byte) 3));
                    break;
                } else {
                    lf2Var2.getMessagesController().k5(lf2Var2.x.id, lf2Var2.w, lf2Var2.O ? lf2Var2.Q : lf2.m0(false), lf2Var2.W, false, lf2Var2, lf2Var2.d1, lf2Var2.O, lf2Var2.c1, ef2Var, new cf2(lf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                lf2Var.getClass();
                lf2Var.presentFragment(new q2f(6, null));
                break;
            case 4:
                lf2Var.finishFragment();
                break;
            case 5:
                lf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                e92 e92Var = new e92(lf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = e92Var;
                lf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
