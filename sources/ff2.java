// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff2 implements ud, wh7, tk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of2 b;

    public /* synthetic */ ff2(of2 of2Var, byte b) {
        this.a = b;
        this.b = of2Var;
    }

    @Override // wh7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        of2 of2Var = this.b;
        switch (b) {
            case 2:
                of2Var.r0(false);
                return true;
            case 3:
                of2Var.r0(false);
                return true;
            default:
                return of2Var.o0(tL_error);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        of2 of2Var = this.b;
        switch (b) {
            case 0:
                of2Var.p0(true);
                break;
            case 1:
                of2 of2Var2 = this.b;
                of2Var2.r0(true);
                hf2 hf2Var = new hf2(of2Var2, b2);
                if (!of2Var2.L && !of2Var2.M) {
                    of2Var2.getMessagesController().k(of2Var2.x.id, of2Var2.w, of2Var2.Z0, of2Var2, true, hf2Var, new ff2(of2Var2, (byte) 3));
                    break;
                } else {
                    of2Var2.getMessagesController().e5(of2Var2.x.id, of2Var2.w, of2Var2.L ? of2Var2.N : of2.f0(false), of2Var2.T, false, of2Var2, of2Var2.a1, of2Var2.L, of2Var2.Z0, hf2Var, new ff2(of2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                of2Var.getClass();
                of2Var.presentFragment(new tfc(6, null));
                break;
            case 4:
                of2Var.finishFragment();
                break;
            case 5:
                of2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                l92 l92Var = new l92(of2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = l92Var;
                of2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // tk7
    public final void run(long j) {
        this.b.n0(j);
    }
}
