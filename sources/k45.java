// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class k45 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ rfc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k45(boolean[] zArr, rfc rfcVar) {
        super(3);
        this.X = zArr;
        this.Y = rfcVar;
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
