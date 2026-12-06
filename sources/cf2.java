// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf2 implements td, ch7, ak7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf2 b;

    public /* synthetic */ cf2(lf2 lf2Var, byte b) {
        this.a = b;
        this.b = lf2Var;
    }

    @Override // ch7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        lf2 lf2Var = this.b;
        switch (b) {
            case 2:
                lf2Var.q0(false);
                return true;
            case 3:
                lf2Var.q0(false);
                return true;
            default:
                return lf2Var.n0(tL_error);
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.o0(true);
                break;
            case 1:
                lf2 lf2Var2 = this.b;
                lf2Var2.q0(true);
                ef2 ef2Var = new ef2(lf2Var2, b2);
                if (!lf2Var2.L && !lf2Var2.M) {
                    lf2Var2.getMessagesController().k(lf2Var2.x.id, lf2Var2.w, lf2Var2.Z0, lf2Var2, true, ef2Var, new cf2(lf2Var2, (byte) 3));
                    break;
                } else {
                    lf2Var2.getMessagesController().e5(lf2Var2.x.id, lf2Var2.w, lf2Var2.L ? lf2Var2.N : lf2.e0(false), lf2Var2.T, false, lf2Var2, lf2Var2.a1, lf2Var2.L, lf2Var2.Z0, ef2Var, new cf2(lf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                lf2Var.getClass();
                lf2Var.presentFragment(new lfc(6, null));
                break;
            case 4:
                lf2Var.finishFragment();
                break;
            case 5:
                lf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                j92 j92Var = new j92(lf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = j92Var;
                lf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // ak7
    public final void run(long j) {
        this.b.m0(j);
    }
}
