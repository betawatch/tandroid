// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class l85 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ qmc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(boolean[] zArr, qmc qmcVar) {
        super(3);
        this.X = zArr;
        this.Y = qmcVar;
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
