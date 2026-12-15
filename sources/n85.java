// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class n85 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ xmc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n85(boolean[] zArr, xmc xmcVar) {
        super(3);
        this.X = zArr;
        this.Y = xmcVar;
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
