// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class td2 implements te, sf7, qi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce2 b;

    public /* synthetic */ td2(ce2 ce2Var, byte b) {
        this.a = b;
        this.b = ce2Var;
    }

    @Override // sf7
    public final boolean i(jxb jxbVar) {
        byte b = this.a;
        ce2 ce2Var = this.b;
        switch (b) {
            case 2:
                ce2Var.x0(false);
                return true;
            case 3:
                ce2Var.x0(false);
                return true;
            default:
                return ce2Var.u0(jxbVar);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        ce2 ce2Var = this.b;
        switch (b) {
            case 0:
                ce2Var.v0(true);
                break;
            case 1:
                ce2 ce2Var2 = this.b;
                ce2Var2.x0(true);
                vd2 vd2Var = new vd2(ce2Var2, b2);
                if (!ce2Var2.O && !ce2Var2.P) {
                    ce2Var2.getMessagesController().k(ce2Var2.x.id, ce2Var2.w, ce2Var2.c1, ce2Var2, true, vd2Var, new td2(ce2Var2, (byte) 3));
                    break;
                } else {
                    ce2Var2.getMessagesController().i5(ce2Var2.x.id, ce2Var2.w, ce2Var2.O ? ce2Var2.Q : ce2.l0(false), ce2Var2.W, false, ce2Var2, ce2Var2.d1, ce2Var2.O, ce2Var2.c1, vd2Var, new td2(ce2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                ce2Var.getClass();
                ce2Var.presentFragment(new nef(6, null));
                break;
            case 4:
                ce2Var.finishFragment();
                break;
            case 5:
                ce2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                y72 y72Var = new y72(ce2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = y72Var;
                ce2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        this.b.t0(j);
    }
}
