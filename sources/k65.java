// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class k65 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ fkc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k65(boolean[] zArr, fkc fkcVar) {
        super(3);
        this.X = zArr;
        this.Y = fkcVar;
    }

    @Override // org.telegram.ui.PasscodeActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.X[0]) {
            return;
        }
        this.Y.a("PASSCODE_FAILED");
    }
}
