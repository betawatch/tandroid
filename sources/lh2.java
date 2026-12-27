// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh2 implements ve, wp7, us7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;

    public /* synthetic */ lh2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override // wp7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        uh2 uh2Var = this.b;
        switch (b) {
            case 2:
                uh2Var.y0(false);
                return true;
            case 3:
                uh2Var.y0(false);
                return true;
            default:
                return uh2Var.v0(tL_error);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                uh2Var.w0(true);
                break;
            case 1:
                uh2 uh2Var2 = this.b;
                uh2Var2.y0(true);
                nh2 nh2Var = new nh2(uh2Var2, b2);
                if (!uh2Var2.O && !uh2Var2.P) {
                    uh2Var2.getMessagesController().k(uh2Var2.x.id, uh2Var2.w, uh2Var2.c1, uh2Var2, true, nh2Var, new lh2(uh2Var2, (byte) 3));
                    break;
                } else {
                    uh2Var2.getMessagesController().k5(uh2Var2.x.id, uh2Var2.w, uh2Var2.O ? uh2Var2.Q : uh2.m0(false), uh2Var2.W, false, uh2Var2, uh2Var2.d1, uh2Var2.O, uh2Var2.c1, nh2Var, new lh2(uh2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                uh2Var.getClass();
                uh2Var.presentFragment(new ybe(6, null));
                break;
            case 4:
                uh2Var.finishFragment();
                break;
            case 5:
                uh2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                eb2 eb2Var = new eb2(uh2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = eb2Var;
                uh2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // us7
    public final void run(long j) {
        this.b.u0(j);
    }
}
