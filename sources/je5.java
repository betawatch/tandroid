// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class je5 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ cxc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je5(boolean[] zArr, cxc cxcVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = cxcVar;
    }

    @Override // org.telegram.ui.PasscodeActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.a0[0]) {
            return;
        }
        this.b0.a("PASSCODE_FAILED");
    }
}
