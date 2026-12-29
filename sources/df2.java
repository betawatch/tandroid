// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class df2 implements re, yj7, wm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf2 b;

    public /* synthetic */ df2(mf2 mf2Var, byte b) {
        this.a = b;
        this.b = mf2Var;
    }

    @Override // yj7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        mf2 mf2Var = this.b;
        switch (b) {
            case 2:
                mf2Var.y0(false);
                return true;
            case 3:
                mf2Var.y0(false);
                return true;
            default:
                return mf2Var.v0(tL_error);
        }
    }

    @Override // wm7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        mf2 mf2Var = this.b;
        switch (b) {
            case 0:
                mf2Var.w0(true);
                break;
            case 1:
                mf2 mf2Var2 = this.b;
                mf2Var2.y0(true);
                ff2 ff2Var = new ff2(mf2Var2, b2);
                if (!mf2Var2.O && !mf2Var2.P) {
                    mf2Var2.getMessagesController().k(mf2Var2.x.id, mf2Var2.w, mf2Var2.c1, mf2Var2, true, ff2Var, new df2(mf2Var2, (byte) 3));
                    break;
                } else {
                    mf2Var2.getMessagesController().i5(mf2Var2.x.id, mf2Var2.w, mf2Var2.O ? mf2Var2.Q : mf2.m0(false), mf2Var2.W, false, mf2Var2, mf2Var2.d1, mf2Var2.O, mf2Var2.c1, ff2Var, new df2(mf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                mf2Var.getClass();
                mf2Var.presentFragment(new i6f(6, null));
                break;
            case 4:
                mf2Var.finishFragment();
                break;
            case 5:
                mf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                f92 f92Var = new f92(mf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = f92Var;
                mf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
