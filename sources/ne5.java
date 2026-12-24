// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ne5 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ kyc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne5(boolean[] zArr, kyc kycVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = kycVar;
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
