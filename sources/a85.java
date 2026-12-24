// default package

import org.telegram.tlgen.TLMethod_account_declinePasswordReset;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a85 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ a85(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new lkc(6, null));
                break;
            case 1:
                twoStepVerificationActivity.finishFragment();
                break;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TLMethod_account_declinePasswordReset(), new xjc(twoStepVerificationActivity, (byte) 0));
                break;
            case 3:
                twoStepVerificationActivity.d0();
                break;
            case 4:
                twoStepVerificationActivity.A0();
                break;
            default:
                twoStepVerificationActivity.A0();
                break;
        }
    }
}
