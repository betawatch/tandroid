// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements vd, wi7, tl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ of2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override // wi7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        xf2 xf2Var = this.b;
        switch (b) {
            case 2:
                xf2Var.r0(false);
                return true;
            case 3:
                xf2Var.r0(false);
                return true;
            default:
                return xf2Var.o0(tL_error);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                xf2Var.p0(true);
                break;
            case 1:
                xf2 xf2Var2 = this.b;
                xf2Var2.r0(true);
                qf2 qf2Var = new qf2(xf2Var2, b2);
                if (!xf2Var2.L && !xf2Var2.M) {
                    xf2Var2.getMessagesController().k(xf2Var2.x.id, xf2Var2.w, xf2Var2.Z0, xf2Var2, true, qf2Var, new of2(xf2Var2, (byte) 3));
                    break;
                } else {
                    xf2Var2.getMessagesController().e5(xf2Var2.x.id, xf2Var2.w, xf2Var2.L ? xf2Var2.N : xf2.f0(false), xf2Var2.T, false, xf2Var2, xf2Var2.a1, xf2Var2.L, xf2Var2.Z0, qf2Var, new of2(xf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                xf2Var.getClass();
                xf2Var.presentFragment(new thc(6, null));
                break;
            case 4:
                xf2Var.finishFragment();
                break;
            case 5:
                xf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                l92 l92Var = new l92(xf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = l92Var;
                xf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // tl7
    public final void run(long j) {
        this.b.n0(j);
    }
}
