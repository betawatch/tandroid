// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg2 implements wd, qo7, mr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah2 b;

    public /* synthetic */ rg2(ah2 ah2Var, byte b) {
        this.a = b;
        this.b = ah2Var;
    }

    @Override // qo7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        ah2 ah2Var = this.b;
        switch (b) {
            case 2:
                ah2Var.x0(false);
                return true;
            case 3:
                ah2Var.x0(false);
                return true;
            default:
                return ah2Var.u0(tL_error);
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        ah2 ah2Var = this.b;
        switch (b) {
            case 0:
                ah2Var.v0(true);
                break;
            case 1:
                ah2 ah2Var2 = this.b;
                ah2Var2.x0(true);
                tg2 tg2Var = new tg2(ah2Var2, b2);
                if (!ah2Var2.O && !ah2Var2.P) {
                    ah2Var2.getMessagesController().k(ah2Var2.x.id, ah2Var2.w, ah2Var2.c1, ah2Var2, true, tg2Var, new rg2(ah2Var2, (byte) 3));
                    break;
                } else {
                    ah2Var2.getMessagesController().e5(ah2Var2.x.id, ah2Var2.w, ah2Var2.O ? ah2Var2.Q : ah2.l0(false), ah2Var2.W, false, ah2Var2, ah2Var2.d1, ah2Var2.O, ah2Var2.c1, tg2Var, new rg2(ah2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                ah2Var.getClass();
                ah2Var.presentFragment(new mqc(6, null));
                break;
            case 4:
                ah2Var.finishFragment();
                break;
            case 5:
                ah2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                oa2 oa2Var = new oa2(ah2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = oa2Var;
                ah2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // mr7
    public final void run(long j) {
        this.b.t0(j);
    }
}
