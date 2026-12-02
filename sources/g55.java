// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
