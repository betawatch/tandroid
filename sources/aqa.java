// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class aqa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bta b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TwoStepVerificationActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ bvb f;

    public /* synthetic */ aqa(bta btaVar, bvb bvbVar, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = btaVar;
        this.f = bvbVar;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvb bvbVar = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                if (bvbVar == null && twoStepVerificationActivity != null) {
                    oed oedVar = (oed) tLObject;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    yyb k0 = twoStepVerificationActivity.k0();
                    gxd gxdVar = new gxd();
                    gxdVar.password = k0;
                    gxdVar.period = 600;
                    ConnectionsManager.getInstance(btaVar.a).sendRequest(gxdVar, new tpa(btaVar, twoStepVerificationActivity, z, (byte) 1));
                    break;
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                    }
                    d41.d0(bvbVar != null ? bvbVar.text : "NULL_ERROR");
                    break;
                }
            default:
                if (!(tLObject instanceof ofd)) {
                    btaVar.Q1(bvbVar, twoStepVerificationActivity, z);
                    break;
                } else {
                    ofd ofdVar = (ofd) tLObject;
                    yhf.h(btaVar.a).y = ofdVar;
                    yhf.h(btaVar.a).u(false);
                    btaVar.D1(ofdVar.tmp_password, twoStepVerificationActivity, z, null);
                    break;
                }
        }
    }

    public /* synthetic */ aqa(bta btaVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, bvb bvbVar) {
        this.b = btaVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = bvbVar;
    }
}
