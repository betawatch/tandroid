// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;

    public /* synthetic */ kfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                kfa kfaVar = qfaVar.e0;
                if (qfaVar.x != null) {
                    qfaVar.f0 = r1.S() / qfaVar.x.U();
                    pfa pfaVar = qfaVar.R;
                    if (pfaVar != null) {
                        pfaVar.Zc = (qfaVar.x.U() - qfaVar.x.S()) / 1000;
                        qfaVar.R.n4();
                        gga seekBarWaveform = qfaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = qfaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            dg2 dg2Var = seekBarWaveform.n;
                            if (dg2Var != null) {
                                dg2Var.invalidate();
                            }
                        }
                    }
                    if (qfaVar.x.c0()) {
                        cn.r(kfaVar);
                        cn.h3(kfaVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                qfaVar.c();
                break;
            case 2:
                qfaVar.b();
                break;
            default:
                if (qfaVar.d == null) {
                    cn.g3(new kfa(qfaVar, (byte) 2));
                    dg2 dg2Var2 = qfaVar.S;
                    if (dg2Var2 != null) {
                        dg2Var2.setVisibility(0);
                        qfaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
