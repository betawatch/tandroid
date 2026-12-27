// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id5 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ id5(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new mae(6, null));
                break;
            case 1:
                twoStepVerificationActivity.finishFragment();
                break;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new kqc(), new v9e(twoStepVerificationActivity, (byte) 0));
                break;
            case 3:
                twoStepVerificationActivity.l0();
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
