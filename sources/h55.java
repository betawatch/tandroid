// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class h55 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ shc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h55(boolean[] zArr, shc shcVar) {
        super(3);
        this.X = zArr;
        this.Y = shcVar;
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
