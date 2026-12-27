// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh2 implements ve, ip7, gs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;

    public /* synthetic */ kh2(th2 th2Var, byte b) {
        this.a = b;
        this.b = th2Var;
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        th2 th2Var = this.b;
        switch (b) {
            case 2:
                th2Var.y0(false);
                return true;
            case 3:
                th2Var.y0(false);
                return true;
            default:
                return th2Var.v0(tL_error);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        th2 th2Var = this.b;
        switch (b) {
            case 0:
                th2Var.w0(true);
                break;
            case 1:
                th2 th2Var2 = this.b;
                th2Var2.y0(true);
                mh2 mh2Var = new mh2(th2Var2, b2);
                if (!th2Var2.O && !th2Var2.P) {
                    th2Var2.getMessagesController().k(th2Var2.x.id, th2Var2.w, th2Var2.c1, th2Var2, true, mh2Var, new kh2(th2Var2, (byte) 3));
                    break;
                } else {
                    th2Var2.getMessagesController().k5(th2Var2.x.id, th2Var2.w, th2Var2.O ? th2Var2.Q : th2.m0(false), th2Var2.W, false, th2Var2, th2Var2.d1, th2Var2.O, th2Var2.c1, mh2Var, new kh2(th2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                th2Var.getClass();
                th2Var.presentFragment(new mae(6, null));
                break;
            case 4:
                th2Var.finishFragment();
                break;
            case 5:
                th2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                db2 db2Var = new db2(th2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = db2Var;
                th2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // gs7
    public final void run(long j) {
        this.b.u0(j);
    }
}
