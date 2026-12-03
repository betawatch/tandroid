// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class a65 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ pic Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a65(boolean[] zArr, pic picVar) {
        super(3);
        this.X = zArr;
        this.Y = picVar;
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
