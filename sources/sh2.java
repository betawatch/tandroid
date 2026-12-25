// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh2 implements we, op7, ks7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;

    public /* synthetic */ sh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override // op7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 2:
                bi2Var.y0(false);
                return true;
            case 3:
                bi2Var.y0(false);
                return true;
            default:
                return bi2Var.v0(tL_error);
        }
    }

    @Override // ks7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.w0(true);
                break;
            case 1:
                bi2 bi2Var2 = this.b;
                bi2Var2.y0(true);
                uh2 uh2Var = new uh2(bi2Var2, b2);
                if (!bi2Var2.O && !bi2Var2.P) {
                    bi2Var2.getMessagesController().k(bi2Var2.x.id, bi2Var2.w, bi2Var2.c1, bi2Var2, true, uh2Var, new sh2(bi2Var2, (byte) 3));
                    break;
                } else {
                    bi2Var2.getMessagesController().j5(bi2Var2.x.id, bi2Var2.w, bi2Var2.O ? bi2Var2.Q : bi2.l0(false), bi2Var2.W, false, bi2Var2, bi2Var2.d1, bi2Var2.O, bi2Var2.c1, uh2Var, new sh2(bi2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                bi2Var.getClass();
                bi2Var.presentFragment(new lrc(6, null));
                break;
            case 4:
                bi2Var.finishFragment();
                break;
            case 5:
                bi2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                jb2 jb2Var = new jb2(bi2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = jb2Var;
                bi2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
