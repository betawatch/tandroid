// default package

import org.telegram.tlgen.TLMethod_account_declinePasswordReset;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd5 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ pd5(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new usc(6, null));
                break;
            case 1:
                twoStepVerificationActivity.finishFragment();
                break;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TLMethod_account_declinePasswordReset(), new dsc(twoStepVerificationActivity, (byte) 0));
                break;
            case 3:
                twoStepVerificationActivity.k0();
                break;
            case 4:
                twoStepVerificationActivity.H0();
                break;
            default:
                twoStepVerificationActivity.H0();
                break;
        }
    }
}
