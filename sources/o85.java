// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class o85 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ zmc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o85(boolean[] zArr, zmc zmcVar) {
        super(3);
        this.X = zArr;
        this.Y = zmcVar;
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
