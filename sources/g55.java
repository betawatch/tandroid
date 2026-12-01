// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class g55 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ vhc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g55(boolean[] zArr, vhc vhcVar) {
        super(3);
        this.X = zArr;
        this.Y = vhcVar;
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
