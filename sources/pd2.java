// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd2 implements ed, od7, mg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ pd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // od7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 2:
                yd2Var.o0(false);
                return true;
            case 3:
                yd2Var.o0(false);
                return true;
            default:
                return yd2Var.l0(tL_error);
        }
    }

    @Override // mg7
    public final void run(long j) {
        this.b.k0(j);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.m0(true);
                break;
            case 1:
                yd2 yd2Var2 = this.b;
                yd2Var2.o0(true);
                rd2 rd2Var = new rd2(yd2Var2, b2);
                if (!yd2Var2.L && !yd2Var2.M) {
                    yd2Var2.getMessagesController().k(yd2Var2.x.id, yd2Var2.w, yd2Var2.Z0, yd2Var2, true, rd2Var, new pd2(yd2Var2, (byte) 3));
                    break;
                } else {
                    yd2Var2.getMessagesController().d5(yd2Var2.x.id, yd2Var2.w, yd2Var2.L ? yd2Var2.N : yd2.c0(false), yd2Var2.T, false, yd2Var2, yd2Var2.a1, yd2Var2.L, yd2Var2.Z0, rd2Var, new pd2(yd2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                yd2Var.getClass();
                yd2Var.presentFragment(new gac(6, null));
                break;
            case 4:
                yd2Var.finishFragment();
                break;
            case 5:
                yd2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                w72 w72Var = new w72(yd2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = w72Var;
                yd2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
